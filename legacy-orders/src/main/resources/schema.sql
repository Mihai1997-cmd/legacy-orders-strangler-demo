CREATE TABLE IF NOT EXISTS orders (
    id              SERIAL PRIMARY KEY,
    cust_id         VARCHAR(50)     NOT NULL,
    cust_name       VARCHAR(200),
    cust_email      VARCHAR(200),
    product_code    VARCHAR(50)     NOT NULL,
    product_name    VARCHAR(200),
    qty             INTEGER         NOT NULL,
    unit_price_cents INTEGER        NOT NULL,
    total_amt_cents  INTEGER        NOT NULL,
    order_status    VARCHAR(30)     NOT NULL,
    created_at      TIMESTAMP       NOT NULL DEFAULT now()
    );