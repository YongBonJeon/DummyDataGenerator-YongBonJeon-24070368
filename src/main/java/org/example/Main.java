package org.example;

import org.example.config.DatabaseConfig;
import org.example.generator.DataGenerator;
import org.example.generator.GeneratorRegistry;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Usage:
 *   --tables=all --count=50
 *   --tables=users,products --count=100
 *   --tables=orders --count=200
 */
public class Main {

    public static void main(String[] args) throws Exception {
        String tables = "all";
        int count = 10;

        for (String arg : args) {
            if (arg.startsWith("--tables=")) tables = arg.substring("--tables=".length());
            if (arg.startsWith("--count="))  count  = Integer.parseInt(arg.substring("--count=".length()));
        }

        System.out.println("=".repeat(55));
        System.out.println("  Dummy Data Generator");
        System.out.println("=".repeat(55));

        DatabaseConfig db = new DatabaseConfig();
        db.initSchema();

        List<DataGenerator> targets = resolveTargets(tables);
        if (targets.isEmpty()) {
            System.out.println("[ERROR] Unknown table: " + tables);
            System.out.println("  Available: " + GeneratorRegistry.tableNames());
            return;
        }

        System.out.println("\n[Generating] tables=" + tables + ", count=" + count);
        try (Connection conn = db.getConnection()) {
            for (DataGenerator gen : targets) {
                int inserted = gen.generate(conn, count);
                System.out.printf("  -> %-10s : %d rows inserted%n", gen.getTableName(), inserted);
            }

            System.out.println("\n[Sample Data Preview - top 3 rows per table]");
            for (DataGenerator gen : targets) {
                printSample(conn, gen.getTableName(), 3);
            }
        }

        System.out.println("\n[Done]");
    }

    private static List<DataGenerator> resolveTargets(String tables) {
        if ("all".equalsIgnoreCase(tables)) return GeneratorRegistry.getAll();

        List<DataGenerator> result = new ArrayList<>();
        for (String name : tables.split(",")) {
            GeneratorRegistry.findByTable(name.trim()).ifPresent(result::add);
        }
        return result;
    }

    private static void printSample(Connection conn, String table, int limit) throws Exception {
        System.out.println("\n  [" + table + "]");
        try (Statement stmt = conn.createStatement();
             ResultSet rs   = stmt.executeQuery("SELECT * FROM " + table + " LIMIT " + limit)) {
            ResultSetMetaData meta = rs.getMetaData();
            int colCount = meta.getColumnCount();

            // header
            StringBuilder header = new StringBuilder("  ");
            for (int i = 1; i <= colCount; i++) {
                header.append(String.format("%-18s", meta.getColumnName(i)));
            }
            System.out.println(header);
            System.out.println("  " + "-".repeat(colCount * 18));

            // rows
            while (rs.next()) {
                StringBuilder row = new StringBuilder("  ");
                for (int i = 1; i <= colCount; i++) {
                    String val = rs.getString(i);
                    if (val != null && val.length() > 17) val = val.substring(0, 14) + "...";
                    row.append(String.format("%-18s", val == null ? "NULL" : val));
                }
                System.out.println(row);
            }
        }
    }
}
