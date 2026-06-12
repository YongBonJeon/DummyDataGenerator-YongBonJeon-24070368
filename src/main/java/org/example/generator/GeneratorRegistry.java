package org.example.generator;

import org.example.generator.impl.OrderGenerator;
import org.example.generator.impl.ProductGenerator;
import org.example.generator.impl.UserGenerator;

import java.util.*;

public class GeneratorRegistry {

    // Registration order matters: orders depends on users and products
    private static final List<DataGenerator> GENERATORS = List.of(
        new UserGenerator(),
        new ProductGenerator(),
        new OrderGenerator()
    );

    public static List<DataGenerator> getAll() {
        return GENERATORS;
    }

    public static Optional<DataGenerator> findByTable(String tableName) {
        return GENERATORS.stream()
            .filter(g -> g.getTableName().equalsIgnoreCase(tableName))
            .findFirst();
    }

    public static List<String> tableNames() {
        return GENERATORS.stream().map(DataGenerator::getTableName).toList();
    }
}
