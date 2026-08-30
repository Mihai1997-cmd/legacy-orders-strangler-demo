package org.example.legacyorders.old;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Repository
public class OrderRepository {

    private final JdbcTemplate jdbcTemplate;

    public OrderRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int insertOrder(LegacyOrderDto dto) {
        String sql = "INSERT INTO orders " +
                "(cust_id, cust_name, cust_email, product_code, product_name, qty, unit_price_cents, total_amt_cents, order_status, created_at) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        jdbcTemplate.update(sql,
                dto.cust_id, dto.custName, dto.custEmail,
                dto.productCode, dto.productName, dto.qty,
                dto.unitPriceCents, dto.totalAmt, dto.orderStatus,
                Timestamp.valueOf(LocalDateTime.now()));

        return jdbcTemplate.queryForObject(
                "SELECT currval(pg_get_serial_sequence('orders','id'))", Integer.class);
    }
}
