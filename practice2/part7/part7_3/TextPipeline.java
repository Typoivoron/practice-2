package part7.part7_3;

import java.util.*;
import java.util.function.Function;

public class TextPipeline {
    public static void main(String[] args) {
        // Часть A: Композиция функций
        Function<String, String> trim = String::trim;
        Function<String, String> lower = String::toLowerCase;
        Function<String, String> removeExtraSpaces = s -> s.replaceAll("\\s+", " ");
        Function<String, String> capitalize = s -> s.isEmpty() ? s :
                Character.toUpperCase(s.charAt(0)) + s.substring(1);

        Function<String, String> normalize = trim.andThen(lower).andThen(removeExtraSpaces).andThen(capitalize);

        String[] testStrings = {
            "   ПРИВЕТ    МИР   ",
            "  jAVA    ProGRAMMING    is    FUN  ",
            "   hello   world   hello   java   hello  "
        };

        System.out.println("=== Нормализация строк ===");
        for (String s : testStrings) {
            String result = normalize.apply(s);
            System.out.println("\"" + s + "\" -> \"" + result + "\"");
        }

        // Часть B: Локальный класс
        class WordCounter {
            private final String text;

            WordCounter(String text) {
                this.text = text;
            }

            Map<String, Integer> count() {
                Map<String, Integer> freq = new LinkedHashMap<>();
                for (String word : text.toLowerCase().split("\\s+")) {
                    freq.merge(word, 1, Integer::sum);
                }
                return freq;
            }

            String mostFrequent() {
                return count().entrySet().stream()
                        .max(Map.Entry.comparingByValue())
                        .map(Map.Entry::getKey)
                        .orElse("");
            }
        }

        System.out.println("\n=== Частотный анализ ===");
        String normalized = normalize.apply("   hello   world   hello   java   hello  ");
        WordCounter wc = new WordCounter(normalized);
        System.out.println("Текст: \"" + normalized + "\"");
        System.out.println("Частоты: " + wc.count());
        System.out.println("Самое частое слово: " + wc.mostFrequent());
    }
}
