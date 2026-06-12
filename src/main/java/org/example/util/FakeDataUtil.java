package org.example.util;

import java.time.LocalDate;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class FakeDataUtil {

    private static final Random random = new Random();
    private static final AtomicInteger emailSeq = new AtomicInteger(1);

    private static final String[] FIRST_NAMES = {
        "James", "Mary", "John", "Patricia", "Robert", "Jennifer", "Michael", "Linda",
        "William", "Barbara", "David", "Susan", "Richard", "Jessica", "Joseph", "Sarah",
        "Thomas", "Karen", "Charles", "Lisa", "MinJun", "SuYeon", "JiHo", "YeJin",
        "DongHyun", "HaEun", "SeungWoo", "NaYeon", "JunHo", "SoYeon"
    };

    private static final String[] LAST_NAMES = {
        "Smith", "Johnson", "Williams", "Brown", "Jones", "Garcia", "Miller", "Davis",
        "Wilson", "Taylor", "Kim", "Lee", "Park", "Choi", "Jung", "Kang", "Yoon", "Lim",
        "Han", "Shin"
    };

    private static final String[] EMAIL_DOMAINS = {
        "gmail.com", "yahoo.com", "outlook.com", "naver.com", "kakao.com", "example.com"
    };

    private static final String[] USER_STATUSES = {"ACTIVE", "ACTIVE", "ACTIVE", "INACTIVE", "PENDING"};

    private static final String[] PRODUCT_CATEGORIES = {
        "Electronics", "Clothing", "Food", "Books", "Sports", "Home", "Beauty", "Toys"
    };

    private static final String[][] PRODUCT_NAMES_BY_CATEGORY = {
        {"Laptop", "Smartphone", "Tablet", "Headphones", "Monitor", "Keyboard", "Mouse", "SSD"},
        {"T-Shirt", "Jeans", "Jacket", "Sneakers", "Cap", "Socks", "Hoodie", "Dress"},
        {"Coffee Beans", "Instant Noodles", "Green Tea", "Chocolate", "Protein Bar", "Juice"},
        {"Java Programming", "Clean Code", "Design Patterns", "Spring Boot Guide", "SQL Mastery"},
        {"Yoga Mat", "Dumbbell", "Running Shoes", "Water Bottle", "Jump Rope", "Resistance Band"},
        {"Desk Lamp", "Air Purifier", "Vacuum Cleaner", "Coffee Maker", "Bed Sheets"},
        {"Shampoo", "Face Cream", "Sunscreen", "Lip Balm", "Perfume"},
        {"LEGO Set", "Board Game", "RC Car", "Puzzle", "Action Figure"}
    };

    private static final String[] ORDER_STATUSES = {"PENDING", "CONFIRMED", "SHIPPED", "DELIVERED", "CANCELLED"};

    public static String randomFirstName() {
        return FIRST_NAMES[random.nextInt(FIRST_NAMES.length)];
    }

    public static String randomLastName() {
        return LAST_NAMES[random.nextInt(LAST_NAMES.length)];
    }

    public static String randomFullName() {
        return randomFirstName() + " " + randomLastName();
    }

    public static String randomEmail(String firstName, String lastName) {
        String domain = EMAIL_DOMAINS[random.nextInt(EMAIL_DOMAINS.length)];
        int seq = emailSeq.getAndIncrement();
        return (firstName + "." + lastName + seq).toLowerCase() + "@" + domain;
    }

    public static String randomPhone() {
        return String.format("010-%04d-%04d", random.nextInt(10000), random.nextInt(10000));
    }

    public static String randomUserStatus() {
        return USER_STATUSES[random.nextInt(USER_STATUSES.length)];
    }

    public static String randomCategory() {
        return PRODUCT_CATEGORIES[random.nextInt(PRODUCT_CATEGORIES.length)];
    }

    public static String randomProductName(String category) {
        int categoryIdx = -1;
        for (int i = 0; i < PRODUCT_CATEGORIES.length; i++) {
            if (PRODUCT_CATEGORIES[i].equals(category)) {
                categoryIdx = i;
                break;
            }
        }
        if (categoryIdx < 0) categoryIdx = 0;
        String[] names = PRODUCT_NAMES_BY_CATEGORY[categoryIdx];
        return names[random.nextInt(names.length)] + " " + (random.nextInt(900) + 100);
    }

    public static double randomPrice(double min, double max) {
        return Math.round((min + random.nextDouble() * (max - min)) * 100.0) / 100.0;
    }

    public static int randomInt(int min, int max) {
        return min + random.nextInt(max - min + 1);
    }

    public static String randomOrderStatus() {
        return ORDER_STATUSES[random.nextInt(ORDER_STATUSES.length)];
    }

    public static LocalDate randomDateWithin(int daysBack) {
        return LocalDate.now().minusDays(random.nextInt(daysBack));
    }
}
