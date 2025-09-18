package Mirea_java.Zadanie_4;

public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();

        // Пример 1
        String s1 = "anagram";
        String t1 = "nagaram";
        System.out.println("s = '" + s1 + "', t = '" + t1 + "'");
        System.out.println("Результат: " + solution.isAnagram(s1, t1));
        System.out.println("Ожидаемый: true");
        System.out.println("---");

        // Пример 2
        String s2 = "rat";
        String t2 = "car";
        System.out.println("s = '" + s2 + "', t = '" + t2 + "'");
        System.out.println("Результат: " + solution.isAnagram(s2, t2));
        System.out.println("Ожидаемый: false");
        System.out.println("---");
    }
}
