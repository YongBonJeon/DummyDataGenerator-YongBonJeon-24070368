package org.example.generator;

import java.sql.Connection;

public interface DataGenerator {
    String getTableName();
    int generate(Connection conn, int count) throws Exception;
}
