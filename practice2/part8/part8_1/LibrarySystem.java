package part8.part8_1;

import java.util.*;
import java.util.stream.*;

enum Genre {
    FICTION("Художественная литература"),
    SCIENCE("Наука"),
    HISTORY("История"),
    PROGRAMMING("Программирование"),
    ART("Искусство");

    private final String russianName;

    Genre(String russianName) {
        this.russianName = russianName;
    }

    public String getRussianName() { return russianName; }

    public static Genre fromString(String name) {
        for (Genre g : values()) {
            if (g.russianName.equalsIgnoreCase(name)) return g;
        }
        throw new IllegalArgumentException("Неизвестный жанр: " + name);
    }
}

record Book(String title, String author, int year, Genre genre, double price) {
    Book {
        if (title == null || title.isEmpty()) throw new IllegalArgumentException("Название не может быть пустым");
        if (author == null || author.isEmpty()) throw new IllegalArgumentException("Автор не может быть пустым");
        if (year < 1450 || year > java.time.Year.now().getValue())
            throw new IllegalArgumentException("Некорректный год");
        if (price < 0) throw new IllegalArgumentException("Цена не может быть отрицательной");
    }
}

sealed interface LibraryItem permits PhysicalBook, EBook {
    String getInfo();
    Book book();
}

record PhysicalBook(Book book, String shelf) implements LibraryItem {
    @Override
    public String getInfo() {
        return String.format("[Физ.] \"%s\" — %s (%d), полка: %s, %.0f руб.",
                book.title(), book.author(), book.year(), shelf, book.price());
    }
}

record EBook(Book book, String format, double sizeMB) implements LibraryItem {
    @Override
    public String getInfo() {
        return String.format("[Эл.]  \"%s\" — %s (%d), %s, %.1f МБ, %.0f руб.",
                book.title(), book.author(), book.year(), format, sizeMB, book.price());
    }
}

interface Searchable {
    default boolean matches(String query) {
        return getInfo().toLowerCase().contains(query.toLowerCase());
    }

    String getInfo();

    static <T extends Searchable> List<T> search(List<T> items, String query) {
        return items.stream().filter(i -> i.matches(query)).toList();
    }
}

class Library {
    private final List<LibraryItem> items = new ArrayList<>();

    public void add(LibraryItem item) {
        items.add(item);
    }

    public void printCatalog() {
        System.out.println("=== Каталог библиотеки ===");
        for (LibraryItem item : items) {
            switch (item) {
                case PhysicalBook pb -> System.out.println(pb.getInfo());
                case EBook eb -> System.out.println(eb.getInfo());
            }
        }
    }

    public Map<Genre, List<LibraryItem>> groupByGenre() {
        EnumMap<Genre, List<LibraryItem>> map = new EnumMap<>(Genre.class);
        for (Genre g : Genre.values()) map.put(g, new ArrayList<>());
        for (LibraryItem item : items) {
            map.get(item.book().genre()).add(item);
        }
        return map;
    }

    public double totalValue() {
        return items.stream()
                .map(LibraryItem::book)
                .map(Book::price)
                .reduce(0.0, Double::sum);
    }

    public Optional<LibraryItem> mostExpensive() {
        return items.stream()
                .max(Comparator.comparingDouble(i -> i.book().price()));
    }

    public List<String> authorsByGenre(Genre genre) {
        return items.stream()
                .filter(i -> i.book().genre() == genre)
                .map(i -> i.book().author())
                .distinct()
                .sorted()
                .toList();
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Library library = new Library();

        library.add(new PhysicalBook(new Book("Война и мир", "Толстой Л.Н.", 1869, Genre.FICTION, 800), "A-1"));
        library.add(new PhysicalBook(new Book("Краткая история времени", "Хокинг С.", 1988, Genre.SCIENCE, 650), "B-3"));
        library.add(new EBook(new Book("Java. Эффективное программирование", "Блох Дж.", 2018, Genre.PROGRAMMING, 1200), "PDF", 15.4));
        library.add(new PhysicalBook(new Book("Мастер и Маргарита", "Булгаков М.А.", 1967, Genre.FICTION, 500), "A-2"));
        library.add(new EBook(new Book("Clean Code", "Мартин Р.", 2008, Genre.PROGRAMMING, 1500), "EPUB", 8.2));
        library.add(new PhysicalBook(new Book("Sapiens", "Харари Ю.Н.", 2011, Genre.HISTORY, 900), "C-1"));
        library.add(new EBook(new Book("Python Crash Course", "Мэтиз Э.", 2019, Genre.PROGRAMMING, 1100), "PDF", 12.0));
        library.add(new PhysicalBook(new Book("Искусство войны", "Сунь-Цзы", 500, Genre.HISTORY, 400), "C-2"));

        library.printCatalog();

        System.out.println("\n=== По жанрам ===");
        library.groupByGenre().forEach((genre, list) -> {
            if (!list.isEmpty()) {
                System.out.println(genre.getRussianName() + ": " + list.size() + " книг(и)");
            }
        });

        System.out.printf("\nОбщая стоимость: %.0f руб.%n", library.totalValue());

        library.mostExpensive().ifPresent(item ->
                System.out.println("Самая дорогая: " + item.getInfo()));

        System.out.println("\nАвторы (Программирование): " + library.authorsByGenre(Genre.PROGRAMMING));
    }
}
