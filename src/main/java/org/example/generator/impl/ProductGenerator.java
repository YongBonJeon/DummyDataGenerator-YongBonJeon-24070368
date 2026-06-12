package org.example.generator.impl;

import org.example.generator.DataGenerator;
import org.example.util.FakeDataUtil;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;

public class ProductGenerator implements DataGenerator {

    private static final String INSERT_SQL =
        "INSERT INTO products (name, category, price, stock, created_at) VALUES (?, ?, ?, ?, ?)";

    @Override
    public String getTableName() {
        return "products";
    }

    @Override
    public int generate(Connection conn, int count) throws Exception {
        try (PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {
            for (int i = 0; i < count; i++) {
                String category = FakeDataUtil.randomCategory();
                ps.setString(1, FakeDataUtil.randomProductName(category));
                ps.setString(2, category);
                ps.setDouble(3, FakeDataUtil.randomPrice(1.0, 999.99));
                ps.setInt   (4, FakeDataUtil.randomInt(0, 500));
                ps.setDate  (5, Date.valueOf(FakeDataUtil.randomDateWithin(730)));
                ps.addBatch();
            }
            int[] results = ps.executeBatch();
            return results.length;
        }
    }
}
