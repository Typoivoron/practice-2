# Задание 1.2: Модификаторы доступа — таблица

| Строка | Компилируется? | Почему? |
|--------|---------------|---------|
| A | Да | `name` — public, доступно из любого пакета |
| B | Нет | `age` — protected, класс HRSystem в другом пакете и не наследует Employee |
| C | Нет | `salary` — package-private (без модификатора), HRSystem в другом пакете |
| D | Нет | `password` — private, доступно только внутри класса Employee |
| E | Да | `getRole()` — public метод, доступен отовсюду |
| F | Нет | `promote()` — protected, HRSystem в другом пакете и не является наследником |
| G | Нет | `printSummary()` — package-private, другой пакет |
| H | Нет | `validatePassword()` — private, доступен только внутри Employee |
