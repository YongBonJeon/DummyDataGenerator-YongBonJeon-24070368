package org.example.generator.impl;

import org.example.generator.DataGenerator;
import org.example.util.FakeDataUtil;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;

public class UserGenerator implements DataGenerator {

    private static final String INSERT_SQL =
        "INSERT INTO users (name, email, phone, status, created_at) VALUES (?, ?, ?, ?, ?)";

    @Override
    public String getTableName() {
        return "users";
    }

    @Override
    public int generate(Connection conn, int count) throws Exception {
        try (PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {
            for (int i = 0; i < count; i++) {
                String firstName = FakeDataUtil.randomFirstName();
                String lastName  = FakeDataUtil.randomLastName();
                ps.setString(1, firstName + " " + lastName);
                ps.setString(2, FakeDataUtil.randomEmail(firstName, lastName));
                ps.setString(3, FakeDataUtil.randomPhone());
                ps.setString(4, FakeDataUtil.randomUserStatus());
                ps.setDate  (5, Date.valueOf(FakeDataUtil.randomDateWithin(365)));
                ps.addBatch();
            }
            int[] results = ps.executeBatch();
            return results.length;
        }
    }
}
