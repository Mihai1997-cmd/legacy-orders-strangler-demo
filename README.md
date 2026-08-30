# Legacy Monolith → Strangler Pattern Demo

A working example of modernizing a legacy backend **without a rewrite** — the kind of situation most real systems are actually in, where the old system has to keep running while you migrate it piece by piece.

## What's here

- **`legacy-orders/`** — a simulated legacy monolith: denormalized schema, raw SQL via `JdbcTemplate`, inconsistent field naming, a single service class handling validation + pricing + persistence + notifications. This is deliberate — it's meant to represent the kind of system that's accumulated years of quick patches, not a strawman.

- **`modern-gateway/`** — a modern Spring Boot 3 service sitting in front of it, using the **strangler fig pattern**: it decides, per customer, whether an order goes to a clean new system or gets routed to the legacy service. The caller never knows the difference — same request/response shape either way.

## Why this approach

A full rewrite means a big-bang cutover: everything switches at once, and if something's wrong, everything is affected. Migrating incrementally means you move one slice (one customer, one feature) at a time — if something breaks, only that slice is affected, and the rest keeps running untouched on the old system.

## What it demonstrates

- **Anti-corruption layer** — the legacy service's messy JSON format (`cust_id`, `totalAmt`, free-text status) never leaks past the gateway's boundary. Everything outside talks to a clean, consistent API.
- **Resilience** — the gateway calls to legacy are wrapped in circuit breaking and retry (Resilience4j). If legacy is slow or down, the gateway fails gracefully instead of hanging or crashing, and automatically recovers once legacy is back — no redeploy needed.
- **Conditional routing** — a single endpoint (`/orders/route`) picks the destination based on migration status, which is exactly how a real incremental migration works.

## Running it

Each service has its own `docker-compose.yml` for its database.

```bash
# 1. Start legacy service
cd legacy-orders/docker
docker compose up -d
cd ..
# run LegacyOrdersApplication from your IDE, or mvn spring-boot:run

# 2. Start modern gateway
cd ../modern-gateway/docker
docker compose up -d
cd ..
# run ModernGatewayApplication from your IDE, or mvn spring-boot:run
```

- Legacy service: `http://localhost:8081`
- Modern gateway: `http://localhost:8080`

## Key endpoints (modern-gateway)

| Method | Path | Behavior |
|---|---|---|
| POST | `/orders` | Creates directly in the new system |
| POST | `/orders/legacy` | Routes through to the legacy system |
| POST | `/orders/route` | Decides automatically based on customer migration status |
| GET | `/orders` | Lists orders from the new system |

## What I'd do next

- Migrate a read path fully (e.g., order history) so the new database becomes the single source of truth for at least one feature
- Add a small admin view to toggle which customers are "migrated," instead of a static config list
