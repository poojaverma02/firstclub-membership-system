# 🏆 FirstClub Membership System

A production-ready backend system for a **tiered membership program** built with Spring Boot. Designed with clean architecture, extensibility, and concurrency safety in mind.

---

## 📌 Problem Statement

Design a backend system for a membership program that offers:
- Subscription-based memberships with tiered benefits
- Dynamic tier progression based on user activity
- Smooth integration with shopping and checkout journey

---

## 🚀 Tech Stack

| Technology | Purpose |
|---|---|
| Java 17 | Core language |
| Spring Boot 3.5 | Application framework |
| Spring Data JPA | Data access layer |
| Hibernate | ORM |
| H2 Database | In-memory database |
| Lombok | Boilerplate reduction |
| Maven | Build tool |
| Docker | Containerization |

---

## 🏗️ Architecture

```
┌─────────────────────────────────────┐
│         REST API (Controllers)       │
├─────────────────────────────────────┤
│       Service Layer (Interfaces)     │
├─────────────────────────────────────┤
│    Repository Layer (Spring Data)    │
├─────────────────────────────────────┤
│        H2 In-Memory Database         │
└─────────────────────────────────────┘
```

---

## ✨ Features

### Membership Plans
- Monthly (30 days) — ₹99
- Quarterly (90 days) — ₹249
- Yearly (365 days) — ₹899

### Membership Tiers
| Tier | Discount | Free Delivery | Exclusive Deals | Early Access | Priority Support |
|---|---|---|---|---|---|
| 🥈 Silver | 5% | ❌ | ❌ | ❌ | ❌ |
| 🥇 Gold | 10% | ✅ | ✅ | ❌ | ❌ |
| 💎 Platinum | 15% | ✅ | ✅ | ✅ | ✅ |

### Tier Upgrade Criteria (Configurable in DB)
- Number of orders placed
- Total order value
- User cohort membership

### Core Functionality
- ✅ Subscribe to a plan
- ✅ Upgrade / Downgrade tier
- ✅ Cancel subscription
- ✅ Track membership and expiry
- ✅ Auto-expiry via scheduled job
- ✅ Full membership status endpoint

---

## 🔑 Key Design Decisions

### 1. Interface → Implementation Pattern
Every service has an interface (`SubscriptionService`) and implementation (`SubscriptionServiceImpl`), making it easy to swap implementations without changing controllers.

### 2. Configurable Tier Criteria
Tier upgrade criteria (min orders, min order value, cohort) are stored in the database — not hardcoded. Change tier rules by updating a DB row, no code change needed.

### 3. Concurrency Safety
`Subscription` entity uses `@Version` for **optimistic locking**. If two requests try to update the same subscription simultaneously, JPA throws `OptimisticLockException` on the second, preventing data corruption.

### 4. Transactional Integrity
All write operations (subscribe, upgrade, cancel) are annotated with `@Transactional` ensuring atomic operations.

### 5. Auto-Expiry Scheduler
A scheduled job runs every hour to automatically mark expired subscriptions, keeping data consistent without manual intervention.

---

## 📁 Project Structure

```
src/main/java/com/firstclub/membership/
├── controller/
│   ├── MembershipPlanController.java
│   ├── SubscriptionController.java
│   └── TierController.java
├── entity/
│   ├── User.java
│   ├── MembershipPlan.java
│   ├── MembershipTier.java
│   └── Subscription.java
├── enums/
│   ├── PlanDuration.java
│   ├── TierLevel.java
│   └── SubscriptionStatus.java
├── repository/
│   ├── UserRepository.java
│   ├── MembershipPlanRepository.java
│   ├── MembershipTierRepository.java
│   └── SubscriptionRepository.java
├── service/
│   ├── SubscriptionService.java (interface)
│   ├── TierEvaluationService.java (interface)
│   └── impl/
│       ├── SubscriptionServiceImpl.java
│       └── TierEvaluationServiceImpl.java
├── dto/
│   ├── SubscribeRequest.java
│   └── UpgradeRequest.java
├── config/
│   ├── CorsConfig.java
│   ├── DataInitializer.java
│   └── SubscriptionExpiryScheduler.java
└── exception/
    └── GlobalExceptionHandler.java
```

---

## 🛠️ How to Run

### Option 1 — Run with Maven (recommended for development)

**Prerequisites:** Java 17+, Maven 3.8+

```bash
# Clone the repo
git clone https://github.com/YOUR_USERNAME/firstclub-membership-system.git
cd firstclub-membership-system

# Run the app
mvn spring-boot:run
```

App starts at **http://localhost:8081**

### Option 2 — Run with Docker

**Prerequisites:** Docker Desktop

```bash
docker-compose up --build
```

App starts at **http://localhost:8081**

---

## 🗄️ Database Console

H2 in-memory database console available at:
```
http://localhost:8081/h2-console
```
| Field | Value |
|---|---|
| JDBC URL | `jdbc:h2:mem:membershipdb` |
| Username | `sa` |
| Password | *(leave empty)* |

---

## 📡 API Reference

### Membership Plans
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/membership/plans` | Get all active plans |
| GET | `/api/membership/tiers` | Get all tiers with benefits |

### Subscriptions
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/subscriptions/subscribe` | Subscribe to a plan |
| GET | `/api/subscriptions/active/{userId}` | Get active subscription |
| GET | `/api/subscriptions/status/{userId}` | Get full membership status |
| PUT | `/api/subscriptions/upgrade` | Upgrade tier |
| PUT | `/api/subscriptions/downgrade` | Downgrade tier |
| DELETE | `/api/subscriptions/cancel/{userId}` | Cancel subscription |

### Tier Management
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/tiers/evaluate/{userId}` | Evaluate eligible tier |
| POST | `/api/tiers/evaluate-and-upgrade/{userId}` | Auto upgrade tier |

---

## 📝 Sample API Requests

### Subscribe to a plan
```bash
curl -X POST http://localhost:8081/api/subscriptions/subscribe \
  -H "Content-Type: application/json" \
  -d '{"userId": 1, "planId": 1}'
```

### Get membership status
```bash
curl http://localhost:8081/api/subscriptions/status/1
```

### Upgrade tier
```bash
curl -X PUT http://localhost:8081/api/subscriptions/upgrade \
  -H "Content-Type: application/json" \
  -d '{"userId": 1, "newTier": "GOLD"}'
```

---

## 🧪 Test Data (Pre-loaded)

| User | Email | Orders | Order Value | Current Tier |
|---|---|---|---|---|
| User 1 | alice@example.com | 2 | ₹500 | Silver |
| User 2 | bob@example.com | 8 | ₹3000 | Silver (Gold eligible) |
| User 3 | carol@example.com | 25 | ₹15000 | Gold (Platinum eligible) |

---

## 🔮 Future Improvements
- Switch to PostgreSQL for production
- Add JWT authentication
- Implement coupon generation system
- Add order service integration
- Add unit and integration tests

---

## 👨‍💻 Author
Built as part of a backend engineering assignment for FirstClub.
