package part7.part7_1;

import java.util.*;
import java.util.function.*;

public class RefactorStep2 {
    public static void main(String[] args) {
        List<String> cities = new ArrayList<>(Arrays.asList("Москва", "Берлин", "Токио", "Нью-Йорк", "Париж"));

        // 1. Сортировка по длине — НЕЛЬЗЯ заменить на ссылку на метод,
        //    т.к. Comparator.comparingInt(String::length) — это не прямая ссылка, а фабрика.
        //    Но можно использовать Comparator.comparingInt:
        cities.sort(Comparator.comparingInt(String::length));

        // 2. Вывод — ссылка на метод
        cities.forEach(System.out::println);

        // 3. Верхний регистр — ссылка на метод
        Function<String, String> toUpper = String::toUpperCase;

        // 4. Длина > 5 — НЕЛЬЗЯ заменить на ссылку на метод,
        //    т.к. это составная операция (вызов length() + сравнение с 5).
        Predicate<String> isLong = s -> s.length() > 5;

        // 5. s + "!" — НЕЛЬЗЯ заменить на ссылку на метод,
        //    т.к. это конкатенация с литералом, а не вызов одного метода.
        Function<String, String> exclaim = s -> s + "!";

        // 6. Создание списка — ссылка на конструктор
        Supplier<List<String>> listFactory = ArrayList::new;

        // Использование
        List<String> result = listFactory.get();
        for (String city : cities) {
            if (isLong.test(city)) {
                result.add(toUpper.apply(city));
            }
        }
        System.out.println("Длинные города: " + result);
    }
}
