package part7.part7_2;

import java.util.*;
import java.util.stream.*;

record Order(String customer, String product, double price, int quantity, String category) {
    double total() { return price * quantity; }
}

public class OrderAnalytics {
    public static void main(String[] args) {
        List<Order> orders = List.of(
            new Order("Алиса", "Ноутбук", 45000, 1, "Электроника"),
            new Order("Борис", "Мышь", 1500, 2, "Аксессуары"),
            new Order("Алиса", "Монитор", 25000, 1, "Электроника"),
            new Order("Вера", "Книга Java", 1200, 3, "Книги"),
            new Order("Глеб", "Клавиатура", 3500, 1, "Аксессуары"),
            new Order("Борис", "Наушники", 8000, 1, "Аксессуары"),
            new Order("Вера", "Планшет", 30000, 1, "Электроника"),
            new Order("Глеб", "Кабель USB", 500, 5, "Аксессуары"),
            new Order("Алиса", "Книга Python", 900, 2, "Книги"),
            new Order("Борис", "Веб-камера", 4500, 1, "Электроника"),
            new Order("Вера", "Стилус", 2000, 2, "Аксессуары")
        );

        // 1. Заказы дороже 5000
        System.out.println("=== Заказы дороже 5000 руб. ===");
        orders.stream()
              .filter(o -> o.total() > 5000)
              .forEach(System.out::println);

        // 2. Уникальные клиенты по алфавиту
        System.out.println("\n=== Клиенты ===");
        List<String> customers = orders.stream()
                .map(Order::customer)
                .distinct()
                .sorted()
                .toList();
        customers.forEach(System.out::println);

        // 3. Общая выручка
        double totalRevenue = orders.stream()
                .mapToDouble(Order::total)
                .sum();
        System.out.printf("\nОбщая выручка: %.0f руб.%n", totalRevenue);

        // 4. Самый дорогой заказ
        orders.stream()
              .max(Comparator.comparingDouble(Order::total))
              .ifPresent(o -> System.out.println("\nСамый дорогой заказ: " + o + " (итого: " + o.total() + ")"));

        // 5. Количество заказов по категориям
        System.out.println("\n=== Заказы по категориям ===");
        Map<String, Long> byCategory = orders.stream()
                .collect(Collectors.groupingBy(Order::category, Collectors.counting()));
        byCategory.forEach((k, v) -> System.out.println(k + ": " + v));

        // 6. Средняя стоимость по клиенту
        System.out.println("\n=== Средняя стоимость по клиенту ===");
        Map<String, Double> avgByCustomer = orders.stream()
                .collect(Collectors.groupingBy(Order::customer, Collectors.averagingDouble(Order::total)));
        avgByCustomer.forEach((k, v) -> System.out.printf("%s: %.2f руб.%n", k, v));

        // 7. Дорогие (>3000) и дешёвые
        Map<Boolean, List<Order>> partitioned = orders.stream()
                .collect(Collectors.partitioningBy(o -> o.total() > 3000));
        System.out.println("\n=== Дорогие заказы (>3000): " + partitioned.get(true).size() + " ===");
        System.out.println("=== Дешёвые заказы (<=3000): " + partitioned.get(false).size() + " ===");

        // 8. Товары дороже 1000, без дубликатов, в верхнем регистре
        System.out.println("\n=== Товары дороже 1000 руб. ===");
        orders.stream()
              .filter(o -> o.price() > 1000)
              .map(Order::product)
              .distinct()
              .map(String::toUpperCase)
              .forEach(System.out::println);
    }
}
