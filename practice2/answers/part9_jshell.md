# Часть 9: Эксперименты в jshell

## Задание 9.1: Sealed-классы

```
jshell> sealed interface Shape permits Circle, Square {}
|  created interface Shape

jshell> record Circle(double r) implements Shape {}
|  created record Circle

jshell> record Square(double side) implements Shape {}
|  created record Square

jshell> Shape s = new Circle(5)
s ==> Circle[r=5.0]

jshell> s instanceof Circle c ? "Круг r=" + c.r() : "Не круг"
$5 ==> "Круг r=5.0"
```

**Вопрос:** Попробуйте создать `record Triangle(double a) implements Shape {}`. Что произойдёт и почему?

**Ответ:** Код не скомпилируется. Ошибка: `Triangle is not allowed in the sealed hierarchy`. Sealed-интерфейс `Shape` явно указал в `permits` только `Circle` и `Square`. Любой другой класс, не перечисленный в permits, не может реализовать sealed-интерфейс. Чтобы добавить Triangle, нужно изменить объявление: `sealed interface Shape permits Circle, Square, Triangle {}`.

---

## Задание 9.2: Цепочка лямбд

```
jshell> import java.util.function.*

jshell> Function<String, String> trim = String::trim
trim ==> ...

jshell> Function<String, String> upper = String::toUpperCase
upper ==> ...

jshell> Function<String, String> exclaim = s -> s + "!"
exclaim ==> ...

jshell> var pipeline1 = trim.andThen(upper).andThen(exclaim)
pipeline1 ==> ...

jshell> var pipeline2 = exclaim.compose(upper).compose(trim)
pipeline2 ==> ...

jshell> pipeline1.apply("  hello world  ")
$7 ==> "HELLO WORLD!"

jshell> pipeline2.apply("  hello world  ")
$8 ==> "HELLO WORLD!"
```

**Вопрос:** Дают ли `andThen()` и `compose()` одинаковый результат в данном случае? В каком случае результаты будут различаться?

**Ответ:** В данном случае результат одинаковый, потому что порядок выполнения совпадает: trim → upper → exclaim. `andThen` выполняет функции слева направо, а `compose` — справа налево. В pipeline1: `trim.andThen(upper).andThen(exclaim)` = trim → upper → exclaim. В pipeline2: `exclaim.compose(upper).compose(trim)` = trim → upper → exclaim (compose читается справа налево).

Результаты будут различаться, если поменять порядок функций в одном из вариантов, например: `trim.andThen(exclaim).andThen(upper)` даст `"HELLO WORLD!"`, а `upper.compose(exclaim).compose(trim)` тоже `"HELLO WORLD!"` — но если бы exclaim добавлял нечто, меняющее регистр, разница была бы видна. Конкретный пример: если exclaim = `s -> s + "мир"`, то `trim.andThen(upper).andThen(exclaim)` → `"HELLO WORLDмир"`, а `trim.andThen(exclaim).andThen(upper)` → `"HELLO WORLDМИР"`.

---

## Задание 9.3: Сравнение EnumSet и HashSet

```
jshell> enum Color { RED, GREEN, BLUE, YELLOW, CYAN, MAGENTA, WHITE, BLACK }
|  created enum Color

jshell> var enumSet = java.util.EnumSet.of(Color.RED, Color.GREEN, Color.BLUE)
enumSet ==> [RED, GREEN, BLUE]

jshell> var hashSet = new java.util.HashSet<>(java.util.Set.of(Color.RED, Color.GREEN, Color.BLUE))
hashSet ==> [RED, BLUE, GREEN]

jshell> enumSet.contains(Color.RED)
$4 ==> true

jshell> hashSet.contains(Color.RED)
$5 ==> true

jshell> enumSet.getClass().getSimpleName()
$6 ==> "RegularEnumSet"

jshell> hashSet.getClass().getSimpleName()
$7 ==> "HashSet"
```

**Вопрос:** Внутренний класс EnumSet называется `RegularEnumSet`. Почему? Что произойдёт, если enum будет иметь больше 64 констант?

**Ответ:** `RegularEnumSet` использует единственное значение `long` (64 бита) как битовую маску для хранения множества — каждый бит соответствует одной константе enum. Это обеспечивает O(1) для операций add/contains/remove и минимальное потребление памяти. Если enum содержит более 64 констант, JDK автоматически использует `JumboEnumSet`, который хранит данные в массиве `long[]`. Производительность остаётся высокой, но чуть ниже из-за работы с массивом вместо одного long.
