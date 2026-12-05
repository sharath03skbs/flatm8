# Flatm8

A resident welfare association (RWA) management app for small apartment buildings (5-6 floors) in India. It covers maintenance dues, payments, shared expenses and building ledgers, with a few AI-assisted features. This is a learning project built to practice Spring Boot, Angular, system design and authentication.

## Tech stack

- **Backend:** Java, Spring Boot, Spring Data JPA, Flyway
- **Database:** PostgreSQL (Docker)
- **Frontend:** Angular (mobile-first, since residents will mostly use phones)

## Repository layout

```
Flatm8_RWA/
├── flatm8-backend/    Spring Boot API
├── flatm8-frontend/   Angular app (not started yet)
└── README.md
```

## Status

Work in progress.

- [x] Building and Flat schema (Flyway migrations)
- [x] Building and Flat entities and flat endpoints
- [ ] Users, memberships and occupancy
- [ ] Authentication (JWT) and tenant isolation
- [ ] Dues, payments and ledger
- [ ] Expenses with delegation
- [ ] Angular frontend
- [ ] AI-generated statement summaries

## Running the backend locally

Prerequisites: JDK `21`, Docker, Maven (or the included wrapper).

1. Start PostgreSQL:
   ```
   docker compose up -d
   ```
2. Start the API from `flatm8-backend/`:
   ```
   ./mvnw spring-boot:run
   ```
3. Flyway applies the migrations automatically on startup.

## API

| Method | Path         | Description   |
| ------ | ------------ | ------------- |
| POST   | `/api/flats` | Create a flat |

More endpoints will be listed here as they are added.

## Design notes

- Package by feature (`com.flatm8.backend.flat`, `com.flatm8.backend.building`), with classes directly inside each feature package.
- Schema changes go through Flyway migrations only; applied migrations are never edited.
- A flat does not store who lives there. Occupancy will be modelled separately, with dates.
- Secrets such as the JWT signing secret come from environment variables and are never committed.
