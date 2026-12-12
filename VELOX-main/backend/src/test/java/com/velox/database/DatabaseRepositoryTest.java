package com.velox.database;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.velox.IntegrationTest;
import com.velox.auth.domain.Address;
import com.velox.auth.domain.User;
import com.velox.auth.repository.AddressRepository;
import com.velox.auth.repository.UserRepository;
import com.velox.catalog.domain.OpeningHours;
import com.velox.catalog.domain.Product;
import com.velox.catalog.domain.ProductSize;
import com.velox.catalog.domain.Store;
import com.velox.catalog.domain.StoreType;
import com.velox.catalog.repository.FavoriteRepository;
import com.velox.catalog.repository.ProductRepository;
import com.velox.catalog.repository.StoreRepository;
import com.velox.order.domain.DeliveryZone;
import com.velox.order.domain.Order;
import com.velox.order.domain.OrderItem;
import com.velox.order.domain.OrderKind;
import com.velox.order.domain.OrderStatus;
import com.velox.order.domain.PaymentMethod;
import com.velox.order.domain.PaymentStatus;
import com.velox.order.repository.OrderRepository;
import com.velox.order.repository.ZoneRepository;
import com.velox.security.Role;

/**
 * Database repository tests for VELOX.
 *
 * These tests use the project's IntegrationTest base, which starts PostgreSQL 16
 * with Testcontainers and applies the real Flyway migrations.
 *
 * @Transactional rolls back each test so temporary test records are not retained.
 */
@Transactional
class DatabaseRepositoryTest extends IntegrationTest {

    @Autowired private UserRepository users;
    @Autowired private AddressRepository addresses;
    @Autowired private StoreRepository stores;
    @Autowired private ProductRepository products;
    @Autowired private FavoriteRepository favorites;
    @Autowired private ZoneRepository zones;
    @Autowired private OrderRepository orders;

    @Test
    void userRepositoryCanInsertFindAndBlockAUser() {
        String email = uniqueEmail();

        User user = users.insert(email, "Repository Test User", "01012345678",
                Role.CUSTOMER, null, "test-password-hash");

        assertNotNull(user);
        assertTrue(users.emailExists(email));
        assertTrue(users.findByEmail(email).isPresent());
        assertTrue(users.findActiveByPublicId(user.publicId()).isPresent());

        assertTrue(users.setBlocked(user.publicId(), true));
        assertTrue(users.findActiveByPublicId(user.publicId()).isEmpty());
        assertTrue(users.findByPublicId(user.publicId()).orElseThrow().blocked());
    }

    @Test
    void addressRepositoryKeepsAddressesScopedToTheirOwner() {
        User owner = createUser();
        User anotherUser = createUser();

        Address address = new Address(0, "Home", "SAMANNOUD",
                "Test Street, Samannoud", "Next to the main mosque",
                "01012345678", 31.24, 31.13);

        addresses.insert(owner.id(), address);

        assertEquals(1, addresses.countByUser(owner.id()));
        assertEquals("SAMANNOUD", addresses.findByUser(owner.id()).get(0).zone());

        // A different user cannot delete the owner's address.
        long addressId = db.queryForObject(
                "SELECT id FROM addresses WHERE user_id = ?", Long.class, owner.id());
        addresses.delete(anotherUser.id(), addressId);
        assertEquals(1, addresses.countByUser(owner.id()));

        addresses.delete(owner.id(), addressId);
        assertEquals(0, addresses.countByUser(owner.id()));
    }

    @Test
    void storeAndProductRepositoriesCanCreateReadSearchAndUpdate() {
        String storeId = newId("T");
        Store store = new Store(storeId, StoreType.FOOD, "TEST",
                "Unit Test Store", "متجر اختبار", null, null,
                "01012345678", "Test Address", null, OpeningHours.ALWAYS,
                true, null, null, new BigDecimal("10.00"));

        stores.insert(store);
        assertTrue(stores.findById(storeId).isPresent());

        String productId = newId("X");
        String uniqueName = "UnitTestProduct" + UUID.randomUUID().toString().substring(0, 6);
        Product product = new Product(productId, storeId, uniqueName, "منتج اختبار",
                "Initial description", new BigDecimal("25.50"), ProductSize.MEDIUM,
                "TEST", null, true, "Initial English description");

        products.insert(product);

        Product saved = products.findById(productId).orElseThrow();
        assertEquals(storeId, saved.storeId());
        assertEquals(0, new BigDecimal("25.50").compareTo(saved.price()));
        assertEquals(1, products.findByStore(storeId).size());
        assertTrue(products.searchByName("%" + uniqueName + "%").stream()
                .anyMatch(p -> p.id().equals(productId)));

        Product updated = new Product(productId, storeId, uniqueName, "منتج معدل",
                "Updated description", new BigDecimal("30.00"), ProductSize.LARGE,
                "TEST", null, false, "Updated English description");
        products.update(updated);

        Product afterUpdate = products.findById(productId).orElseThrow();
        assertEquals("منتج معدل", afterUpdate.nameAr());
        assertEquals(0, new BigDecimal("30.00").compareTo(afterUpdate.price()));
        assertFalse(afterUpdate.available());
    }

    @Test
    void favoritesRepositoryTogglesAUserFavoriteOnAndOff() {
        User user = createUser();
        String favoriteKey = "store:" + newId("R");

        favorites.toggle(user.id(), favoriteKey);
        assertTrue(favorites.findByUser(user.id()).contains(favoriteKey));

        favorites.toggle(user.id(), favoriteKey);
        assertFalse(favorites.findByUser(user.id()).contains(favoriteKey));
    }

    @Test
    void zoneRepositoryFindsTheSeededSamannoudZone() {
        assertTrue(zones.exists("SAMANNOUD"));

        DeliveryZone zone = zones.findActive("SAMANNOUD").orElseThrow();
        assertEquals("Samannoud", zone.nameEn());
        assertTrue(zone.active());
        assertTrue(zone.fee().compareTo(BigDecimal.ZERO) >= 0);
    }

    @Test
    void orderRepositorySavesOrderItemsAndProtectsStatusUpdates() {
        User customer = createUser();
        String storeId = createStore();
        String productId = createProduct(storeId);

        String code = "ORD-" + UUID.randomUUID().toString().replace("-", "").substring(0, 12);
        Order order = new Order(
                0, code, OrderKind.STORE, customer.id(), storeId, null,
                OrderStatus.PLACED, "SAMANNOUD", "01012345678",
                "Test delivery address", "Near test landmark",
                null, null, null,
                new BigDecimal("40.00"), BigDecimal.ZERO,
                new BigDecimal("15.00"), new BigDecimal("55.00"),
                null, PaymentMethod.CASH, PaymentStatus.COD,
                null, null, null, null, null);

        OrderItem item = new OrderItem(productId, "Test Product", "منتج اختبار",
                new BigDecimal("20.00"), 2, "No onions");

        long orderId = orders.insert(order, List.of(item));

        assertTrue(orders.findById(orderId).isPresent());
        assertEquals(code, orders.findByCode(code).orElseThrow().code());
        assertEquals(1, orders.items(orderId).size());
        assertEquals(0, new BigDecimal("40.00")
                .compareTo(orders.items(orderId).get(0).lineTotal()));

        orders.addEvent(orderId, OrderStatus.PLACED, customer.id());
        assertEquals(1, orders.timeline(orderId).size());

        assertTrue(orders.moveStatus(orderId, OrderStatus.PLACED,
                OrderStatus.ACCEPTED, null));
        assertFalse(orders.moveStatus(orderId, OrderStatus.PLACED,
                OrderStatus.CANCELLED, "stale update"));
        assertEquals(OrderStatus.ACCEPTED,
                orders.findById(orderId).orElseThrow().status());
    }

    private User createUser() {
        return users.insert(uniqueEmail(), "Database Test User", "01012345678",
                Role.CUSTOMER, null, "test-password-hash");
    }

    private String createStore() {
        String id = newId("R");
        stores.insert(new Store(id, StoreType.FOOD, "TEST",
                "Test Store", "متجر اختبار", null, null,
                "01012345678", "Test Address", null, OpeningHours.ALWAYS,
                true, null, null, new BigDecimal("10.00")));
        return id;
    }

    private String createProduct(String storeId) {
        String id = newId("F");
        products.insert(new Product(id, storeId, "Test Product", "منتج اختبار",
                null, new BigDecimal("20.00"), ProductSize.MEDIUM,
                "TEST", null, true, null));
        return id;
    }

    private static String newId(String prefix) {
        return prefix + UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();
    }
}
