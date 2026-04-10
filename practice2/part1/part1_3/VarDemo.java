package part1.part1_3;

import java.util.ArrayList;

public class VarDemo {
    // var field = 10; // Не компилируется — var нельзя использовать для полей класса

    public static void main(String[] args) {
        // 1. int
        var number = 42;
        System.out.println(number + " -> " + ((Object) number).getClass().getSimpleName());

        // 2. String
        var text = "Java";
        System.out.println(text + " -> " + text.getClass().getSimpleName());

        // 3. ArrayList
        var list = new ArrayList<String>();
        list.add("один");
        list.add("два");
        System.out.println(list + " -> " + list.getClass().getSimpleName());

        // 4. Массив
        var arr = new int[]{1, 2, 3};
        System.out.println(java.util.Arrays.toString(arr) + " -> " + arr.getClass().getSimpleName());

        // 5. Собственный объект (используем вложенный класс)
        var account = new Object() { String name = "BankAccount"; };
        System.out.println(account.name + " -> пользовательский объект");

        // --- Случаи, где var НЕ компилируется ---

        // var x; // Не компилируется — var без инициализации: компилятор не может определить тип

        // public static void someMethod(var param) {} // Не компилируется — var нельзя использовать как параметр метода

        // var field = 10; // (см. выше) Не компилируется — var нельзя использовать для полей класса

        // var nothing = null; // Не компилируется — var с null: компилятор не может определить тип
    }
}
