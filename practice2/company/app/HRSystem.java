package company.app;

import company.core.Employee;

public class HRSystem {
    public static void main(String[] args) {
        Employee emp = new Employee("Иван", 30, 80000, "secret");

        System.out.println(emp.name);            // Строка A — OK: public
        // System.out.println(emp.age);          // Строка B — НЕ компилируется: protected, другой пакет, нет наследования
        // System.out.println(emp.salary);       // Строка C — НЕ компилируется: package-private, другой пакет
        // System.out.println(emp.password);     // Строка D — НЕ компилируется: private
        System.out.println(emp.getRole());       // Строка E — OK: public
        // emp.promote(5000);                    // Строка F — НЕ компилируется: protected, другой пакет, нет наследования
        // emp.printSummary();                   // Строка G — НЕ компилируется: package-private, другой пакет
        // emp.validatePassword("secret");       // Строка H — НЕ компилируется: private
    }
}
