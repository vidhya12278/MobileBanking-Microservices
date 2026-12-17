# Mobile Banking Microservices – Java 17 / Spring Boot

A learning/demo project with three independently runnable Maven services:

- `account-service` (8081): create accounts, fetch balance, debit and credit; Spring Data JPA + Hibernate + MySQL.
- `transaction-service` (8082): transfer orchestration, transaction history, Stream API filter; calls account-service and publishes Kafka event.
- `notification-service` (8083): consumes Kafka transfer events and persists notifications.

## Requirements
- JDK 17
- Eclipse IDE for Enterprise Java and Web Developers (or Eclipse + m2e)
- Maven 3.8+
- Docker Desktop

## Start infrastructure
From project root:

```bash
docker compose up -d
```

Wait until MySQL and Kafka are ready.

## Import into Eclipse
1. Extract the ZIP.
2. Eclipse: **File → Import → Maven → Existing Maven Projects**.
3. Select the extracted `mobile-banking` folder (the folder containing the root `pom.xml`).
4. Select all three modules and finish. Right-click project → Maven → Update Project.
5. Set each module's JRE to JDK 17.
6. Run each `*Application.java` as **Java Application** in this order: Account, Transaction, Notification.

Alternatively, build from the root folder:

```bash
mvn clean test
```

## API walkthrough (Postman or curl)
Create source account:

```bash
curl -X POST http://localhost:8081/api/accounts -H "Content-Type: application/json" -d '{"accountNumber":"1001","customerName":"Asha","openingBalance":25000}'
```

Create destination account:

```bash
curl -X POST http://localhost:8081/api/accounts -H "Content-Type: application/json" -d '{"accountNumber":"1002","customerName":"Rahul","openingBalance":5000}'
```

Check balance:

```bash
curl http://localhost:8081/api/accounts/1001
```

Transfer ₹1,500:

```bash
curl -X POST http://localhost:8082/api/transactions/transfer -H "Content-Type: application/json" -d '{"fromAccount":"1001","toAccount":"1002","amount":1500}'
```

Transaction history and Stream API (amount >= ₹10,000):

```bash
curl http://localhost:8082/api/transactions/history/1001
curl http://localhost:8082/api/transactions/large/1001
```

Notifications after Kafka consumption:

```bash
curl http://localhost:8083/api/notifications
```

## Suggested code walkthrough order
1. `Account.java` → understand JPA entity mapping.
2. `AccountRepository.java` → understand JpaRepository and derived query methods.
3. `AccountService.java` → business logic, transactions, exception handling.
4. `AccountController.java` → REST endpoints and request validation.
5. `AccountClient.java` → service-to-service REST communication.
6. `TransactionService.java` → transfer flow, persistence, Kafka producer, Stream API.
7. `TransferEventConsumer.java` → Kafka consumer and notification persistence.
8. `*Test.java` → JUnit 5, Mockito, unit-test patterns.

## Important production caveats
This is an educational starter, **not production banking software**. It intentionally keeps the example small. Real banking transfers need authentication/authorization, encrypted transport, audit trails, idempotency keys, ledger/double-entry accounting, strict decimal and currency rules, limits/fraud checks, reconciliation, observability, retries and dead-letter handling. A distributed transfer must use a robust Saga/outbox design; the simple debit/credit compensation here cannot guarantee atomicity if services or networks fail at the wrong moment. Do not use real customer data or deploy this project for real transactions.
