package part4.part4_2;

public class StringPoolLab {
    public static void main(String[] args) {
        String s1 = "Hello";
        String s2 = "Hello";
        String s3 = new String("Hello");
        String s4 = new String("Hello");
        String s5 = s3.intern();
        String s6 = "Hel" + "lo";
        String half = "Hel";
        String s7 = half + "lo";

        // s1 == s2: true — оба литерала ссылаются на один объект в String Pool
        System.out.println("s1 == s2: " + (s1 == s2) + " | equals: " + s1.equals(s2));

        // s1 == s3: false — new String создаёт новый объект в куче
        System.out.println("s1 == s3: " + (s1 == s3) + " | equals: " + s1.equals(s3));

        // s3 == s4: false — два разных объекта в куче
        System.out.println("s3 == s4: " + (s3 == s4) + " | equals: " + s3.equals(s4));

        // s1 == s5: true — intern() возвращает ссылку из String Pool
        System.out.println("s1 == s5: " + (s1 == s5) + " | equals: " + s1.equals(s5));

        // s1 == s6: true — конкатенация литералов вычисляется на этапе компиляции
        System.out.println("s1 == s6: " + (s1 == s6) + " | equals: " + s1.equals(s6));

        // s1 == s7: false — конкатенация с переменной создаёт новый объект в runtime
        System.out.println("s1 == s7: " + (s1 == s7) + " | equals: " + s1.equals(s7));

        // StringBuilder
        StringBuilder sb = new StringBuilder();
        sb.append('H').append('e').append('l').append('l').append('o');
        String s8 = sb.toString();
        // s1 == s8: false — StringBuilder.toString() создаёт новый объект
        System.out.println("s1 == sb.toString(): " + (s1 == s8) + " | equals: " + s1.equals(s8));
    }
}
