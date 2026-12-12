<div align="center">

<img src="VELOX-main/docs/images/logo.png" alt="VELOX Logo" width="200" />
&nbsp;&nbsp;&nbsp;&nbsp;
<img src="VELOX-main/docs/images/team_logo.png" alt="Team Bytes5 Logo" width="160" />

# VELOX (v2.0.0)

**Local Multi-Store Food & Errand Delivery Platform (Samannoud)**

*"Fast, Reliable Local Delivery — Verified End-to-End."*

**Engineered & Quality-Assured by Team Bytes5**

[![Project Presentation](https://img.shields.io/badge/Project%20Presentation-View%20Slides-4285F4?style=for-the-badge&logo=googledrive&logoColor=white)](https://drive.google.com/drive/folders/13EUS9Y8rgz0W0ILwvXxo_5_3OmcrTwji?usp=sharing)

[![Java](https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=openjdk)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.4-brightgreen?style=for-the-badge&logo=springboot)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue?style=for-the-badge&logo=postgresql)](https://www.postgresql.org/)
[![JUnit 5](https://img.shields.io/badge/JUnit%205-97%2F97%20Passed-25A162?style=for-the-badge&logo=junit5)](https://junit.org/junit5/)
[![Postman](https://img.shields.io/badge/Postman-55%20Assertions-FF6C37?style=for-the-badge&logo=postman)](https://www.postman.com/)
[![Selenium](https://img.shields.io/badge/Selenium-E2E%20Testing-43B02A?style=for-the-badge&logo=selenium)](https://www.selenium.dev/)
[![DEPI](https://img.shields.io/badge/DEPI-Software%20Testing%20Track-1e3a8a?style=for-the-badge)](https://depi.gov.eg/)

</div>

---

**VELOX (v2.0.0)** is a full-stack local food and errand delivery platform built for **Samannoud** using **Java 17+** and **Spring Boot 3.3.4**, backed by **PostgreSQL 16** and **Flyway** deterministic migrations. Developed and verified by **Team Bytes5**, it unifies multi-role operations across **Customers**, **Restaurants/Stores**, **Delivery Drivers**, and **System Administrators**, accompanied by an enterprise-grade, multi-layered **Quality Assurance & Software Testing Portfolio** (Manual GUI, E2E Integration, SQL/Database Audit, JUnit 5 + Testcontainers, Postman/Newman API Security, and Selenium WebDriver).

---

## Project Presentation & QA Deliverables

- **Presentation Slides & Project Folder (Google Drive):** https://drive.google.com/drive/folders/13EUS9Y8rgz0W0ILwvXxo_5_3OmcrTwji?usp=sharing
- **Database Testing Report:** `docs/reports/Database_Testing_Report_Updated.docx`
- **JUnit 5 & Testcontainers Payment Report:** `docs/reports/JUnit_Test_Report_VELOX_Wallet_and_Promo.docx`
- **API & OWASP Security Testing Report:** `docs/reports/VELOX-API-Testing-Report.docx`
- **Selenium E2E Automation Report:** `docs/reports/VELOX-Selenium-Report-EN.docx`
- **Manual Integration Scenarios:** `docs/reports/Integration_4_Scenarios_Completed.docx`
- **Customer GUI & Sign-In Test Cases:** `docs/reports/Velox_GUI_Testing_Report_Customer_Black_Orange.docx` & `docs/reports/Velox_Customer_SignIn_Test_Cases.xlsx`

---

## Table of Contents

- [1. Key Features](#-1-key-features)
- [2. Live Application Screenshots](#-2-live-application-screenshots)
- [3. System Architecture & Tech Stack](#-3-system-architecture--tech-stack)
- [4. Database Schema](#-4-database-schema)
- [5. Getting Started](#-5-getting-started)
- [6. Running Automated Tests](#-6-running-automated-tests)
- [7. Quality Assurance & Testing Portfolio](#-7-quality-assurance--testing-portfolio)
- [8. Project Structure](#-8-project-structure)
- [9. Team Members & Acknowledgments](#-9-team-members--acknowledgments)

---

## 1. Key Features

### Multi-Role Ecosystem (`Customer`, `Restaurant`, `Driver`, `Admin`)
- **Customer Portal & App (`/app/`):** Bilingual Arabic/English (`RTL`/`LTR`) interface, store and menu browsing, promo code validation (`VELOX10`, `FREESHIP`, `WELCOME`), dual payment methods (`Cash` & `Digital Wallet`), real-time order tracking (`Placed` → `Accepted` → `Preparing` → `On the Way` → `Delivered`), and post-delivery ratings/complaints.
- **Digital Wallet & Loyalty Engine:** Instant wallet top-ups with boundary validation, atomic order deductions, automatic refund handling on order cancellation, and idempotent loyalty point accrual (`1 pt per 10 EGP` on delivered orders).
- **Restaurant & Driver Operations:** Dedicated restaurant order boards for status progression and exclusive driver offer assignment for delivery fulfillment.
- **Admin Dashboard (`/admin/`):** Delivery zone management (`SAMANNOUD` city & village rates/ETAs), store governance, promo code creation with usage limits, and platform analytics.
- **Security by Design:** Stateless JWT authentication, role-based access control (`RBAC`), IDOR protection across orders/payments, server-side cart pricing (anti-tampering), SQL/XSS input sanitization, and strict HTTP security headers (`X-Frame-Options: DENY`, `X-Content-Type-Options: nosniff`).

---

## 2. Live Application Screenshots

| Customer Portal — Home & Stores (`/app/`) | Admin Dashboard & Zone Management (`/admin/`) |
| :---: | :---: |
| ![Customer Home](VELOX-main/docs/images/customer_home.png) | ![Admin Dashboard](VELOX-main/docs/images/admin_dashboard.png) |
| **Customer Sign-In & Validation (`/app/`)** | **Cart, Wallet & Promo Checkout (`/app/`)** |
| ![Customer Sign In](VELOX-main/docs/images/customer_signin.png) | ![Checkout](VELOX-main/docs/images/customer_checkout.png) |

---

## 3. System Architecture & Tech Stack

```text
[ Web Interfaces (/app/ & /admin/) & Mobile Client ]
         │  REST API (JSON + Bearer JWT)
         ▼
[ Spring Security & RBAC Filter Chain (Customer / Restaurant / Driver / Admin) ]
         │
         ▼
[ REST Controllers (/api/auth, /api/zones, /api/stores, /api/orders, /api/me, /api/admin) ]
         │
         ▼
[ Service & Payment Layer (@Transactional: Orders, Wallet, Promo Engine, Loyalty) ]
         │
         ▼
[ Persistence Layer (Spring Data JPA) ] ──► [ Flyway Migrations (V1–V7) ] ──► [ PostgreSQL 16 ]
```

### Technology Stack

| Layer | Technologies |
| :--- | :--- |
| **Language & Runtime** | Java 17+ (Tested up to JDK 25) |
| **Backend Framework** | Spring Boot 3.3.4 (Web, Data JPA, Security, Validation) |
| **Database & Migrations** | PostgreSQL 16 (Docker & Testcontainers), Flyway (`V1` to `V7`) |
| **API Documentation** | Springdoc OpenAPI (`/v3/api-docs` & Swagger UI) |
| **Frontend** | Bilingual (`AR`/`EN` with `RTL`/`LTR` support) Web Portal & Admin Console |
| **Testing & QA Stack** | JUnit 5 (Jupiter), Testcontainers, Mockito, Selenium WebDriver 4.35.0, Postman, Newman, pgAdmin 4 |

---

## 4. Database Schema

Managed deterministically via **7 Flyway Migration Scripts** (`V1__accounts.sql` through `V7__product_description_en.sql`) across **21 normalized tables** in the `public` schema:

| Migration / Group | Key Tables | Core Responsibility & Constraints |
| :--- | :--- | :--- |
| **`V1` Accounts & Security** | `users`, `addresses`, `login_attempts`, `audit_log` | User profiles (`public_id`, unique `email`), RBAC roles (`CUSTOMER`, `RESTAURANT`, `DRIVER`, `ADMIN`), saved delivery addresses. |
| **`V2` & `V7` Catalog** | `stores`, `products`, `favorites`, `delivery_zones` | Store listings, bilingual product names/descriptions (`name`, `name_ar`), positive price constraints, active delivery zones (`SAMANNOUD`). |
| **`V3` Orders & Tracking** | `orders`, `order_items`, `order_events`, `order_attachments` | `STORE` and `ERRAND` orders, lifecycle states (`PLACED` → `ACCEPTED` → `PREPARING` → `ON_THE_WAY` → `DELIVERED` / `CANCELLED`), foreign key enforcement. |
| **`V4` Payments & Promos** | `payments`, `wallet_transactions`, `loyalty_points`, `promo_codes` | Wallet balances, refund ledgers, loyalty point records, and discount codes (`VELOX10`, `FREESHIP`, `WELCOME`). |
| **`V5` & `V6` Operations** | `driver_status`, `complaints`, `notifications`, `push_devices`, `reviews` | Real-time driver availability, post-delivery customer complaints/ratings, push notification inbox, and initial seed data. |

---

## 5. Getting Started

### Prerequisites
- **Java 17+** & **Maven** (or included `./mvnw` wrapper)
- **Docker Desktop** (for PostgreSQL 16 and Testcontainers)

### Running the Application (Docker)

1. Start the VELOX stack (Backend + PostgreSQL 16) via Docker:
```bash
docker-compose up -d
# Or on Windows:
START-VELOX.bat
```

2. Access the platform endpoints:
- **Landing & Customer App:** `http://localhost:8080/app/`
- **Admin Dashboard:** `http://localhost:8080/admin/`
- **Swagger API Documentation:** `http://localhost:8080/swagger-ui.html` (or `http://localhost:8090/swagger-ui.html` when running local API profile)

---

## 6. Running Automated Tests

### 1. Backend Unit & Integration Suite (JUnit 5 + Testcontainers)
Runs against a real PostgreSQL 16 container with all Flyway migrations (`V1`–`V7`) applied:
```bash
# Run the full backend test suite (97 tests)
./mvnw verify

# Run specific payment, wallet & promo integration tests (7 tests)
./mvnw test -Dtest=WalletAndPromoApiTest

# Run database migration & repository tests (6 tests)
./mvnw test -Dtest=DatabaseRepositoryTest
```

### 2. REST API & Security Tests (Postman / Newman)
```bash
npx newman run tests/api/velox.postman_collection.json --env-var baseUrl=http://localhost:8090
```

### 3. UI End-to-End Tests (Selenium WebDriver)
Ensure the VELOX server is running on `http://localhost:8080`, then execute from `tests/e2e`:
```bash
cd tests/e2e
mvn test
```

---

## 7. Quality Assurance & Testing Portfolio

**Team Bytes5** executed a comprehensive, 6-layer testing strategy covering functional workflows, database integrity, API security (OWASP Top 10), and browser automation:

| Testing Layer | Tools & Scope | Execution Metrics & Key Findings |
| :--- | :--- | :--- |
| **1. Backend Integration & Payment Engine** | JUnit 5 + Testcontainers (`PostgreSQL 16`) | **97 / 97 Passed (100%)** across all backend suites (`69` core + `28` extended/payment tests). Verified wallet refunds, boundary top-ups, idempotent loyalty points, and promo constraints; caught and locked regression fix for defect `D-04`. |
| **2. REST API & Security Audit** | Postman, Newman & Swagger UI | **55 / 55 Assertions Passed (100%)** (`13` CRUD + `42` Functional/Security) + **7/7 Swagger checks**. Validated OWASP Top 10 defenses (`A01` IDOR/RBAC, `A03` SQL/XSS injection, `A04` price tampering, `A05` security headers, `A07` forged JWTs). |
| **3. Database & SQL Integrity Audit** | PostgreSQL 16 (`pgAdmin 4`) & Flyway | Verified all **21 tables** across `V1–V7` migrations, executed **14 positive/negative SQL constraint test cases** (`TC01`–`TC14`), and passed **6/6** `DatabaseRepositoryTest` repository checks. |
| **4. Selenium UI E2E Automation** | Selenium 4.35.0 + Headless Chrome | **4 / 4 E2E Tests Passed (`8.255 s`)** (`SEL-01` to `SEL-04`). Verified Arabic `RTL` rendering, invalid login error handling, admin dashboard access restriction, and HTTP security headers; resolved environment setup issues (`BUG-S1`, `BUG-S2`). |
| **5. Manual E2E Integration Scenarios** | Multi-Role (`Customer`, `Restaurant`, `Driver`) | Executed **4 end-to-end business workflows** (`12 Pass`, `3 Fail`, `4 Blocked`, `1 Not Executed`). Confirmed happy-path order lifecycle while identifying timeout handling, complaint visibility, and cancellation wallet-refund gaps for remediation. |
| **6. Manual GUI & Sign-In Testing** | Chrome, Edge, Brave (`Windows 11`) | Executed **12 GUI checks** (`9 Pass`, `2 Needs Improvement`, `2 Observations`) and **9 Sign-In test cases** (`7 Pass`, `2 Fail` for missing UI recovery links), confirming cross-browser parity and `RTL`/`LTR` switching. |

---

## 8. Project Structure

```text
velox/
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/velox/
│   │   │   │   ├── config/          # Security, JWT, AdminBootstrap, OpenAPI docs
│   │   │   │   ├── database/        # JPA Entities & Repositories
│   │   │   │   ├── order/           # Order lifecycle, status transitions & APIs
│   │   │   │   ├── payment/         # Digital Wallet, Promo Engine & Loyalty Points
│   │   │   │   └── security/        # PasswordHasher & TokenService
│   │   │   └── resources/
│   │   │       └── db/migration/    # Flyway SQL scripts (V1__accounts to V7__product_description_en)
│   │   └── test/
│   │       └── java/com/velox/      # JUnit 5 & Testcontainers suites (97 tests)
│   └── pom.xml
├── tests/
│   ├── api/                         # Postman collections & Newman test scripts
│   └── e2e/
│       ├── src/test/java/com/velox/e2e/WebsiteE2ETest.java
│       └── pom.xml
├── docs/
│   ├── images/                      # Project logo (logo.png), Team Bytes5 logo (team_logo.png) & UI screenshots
│   └── reports/                     # Word & Excel QA deliverables
├── START-VELOX.bat
└── docker-compose.yml
```

---

## 9. Team Members & Acknowledgments

### Developed & Tested by **Team Bytes5** (DEPI / Software Testing Track):
- **Abdelrhman Naeem** — *UI Automated E2E Testing (Selenium WebDriver)*
- **Hoda Yasser** — *Database & SQL Integrity Testing (PostgreSQL / pgAdmin / Flyway)*
- **Nabeeh Mohamed** — *REST API & OWASP Security Testing (Postman / Newman / Swagger)*
- **Fady Akmal** — *Manual Functional, GUI & Integration Testing*
- **Raheek El-Sayed** — *Automated Backend & Payment Integration Testing (JUnit 5 / Testcontainers)*

We express our sincere appreciation to our mentor, **Dr. Mina Younan**, for his supervision, technical guidance, and continuous support throughout the Software Testing Track, and to the **Digital Egypt Pioneers Initiative (DEPI)** for providing this intensive software engineering and quality assurance program.