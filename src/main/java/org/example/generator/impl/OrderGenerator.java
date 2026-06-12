package org.example.generator.impl;

import org.example.generator.DataGenerator;
import org.example.util.FakeDataUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderGenerator implements DataGenerator {

    private static final String INSERT_SQL =
        "INSERT INTO orders (user_id, product_id, quantity, total_price, status, created_at) VALUES (?, ?, ?, ?, ?, ?)";

    @Override
    public String getTableName() {
        return "orders";
    }

    @Override
    public int generate(Connection conn, int count) throws Exception {
        List<Long> userIds    = fetchIds(conn, "users");
        List<Long> productIds = fetchIds(conn, "products");

        if (userIds.isEmpty() || productIds.isEmpty()) {
            System.out.println("  [WARN] users and products must exist before generating orders.");
            return 0;
        }

        try (PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {
            for (int i = 0; i < count; i++) {
                long   userId    = userIds.get(FakeDataUtil.randomInt(0, userIds.size() - 1));
                long   productId = productIds.get(FakeDataUtil.randomInt(0, productIds.size() - 1));
                int    quantity  = FakeDataUtil.randomInt(1, 10);
                double price     = FakeDataUtil.randomPrice(1.0, 999.99);
                ps.setLong  (1, userId);
                ps.setLong  (2, productId);
                ps.setInt   (3, quantity);
                ps.setDouble(4, Math.round(price * quantity * 100.0) / 100.0);
                ps.setString(5, FakeDataUtil.randomOrderStatus());
                ps.setDate  (6, Date.valueOf(FakeDataUtil.randomDateWithin(180)));
                ps.addBatch();
            }
            int[] results = ps.executeBatch();
            return results.length;
        }
    }

    private List<Long> fetchIds(Connection conn, String table) throws SQLException {
        List<Long> ids = new ArrayList<>();
        try (Statement stmt = conn.createStatement();
             ResultSet rs   = stmt.executeQuery("SELECT id FROM " + table)) {
            while (rs.next()) ids.add(rs.getLong(1));
        }
        return ids;
    }
}
