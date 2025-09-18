package Mirea_java.Zadanie_1;

public class Zadanie_1 {
    public static void main(String[] args) {
        Solution solution = new Solution();

        System.out.println(solution.isValid("()"));
        System.out.println(solution.isValid("()[]{}"));
        System.out.println(solution.isValid("(]"));
        System.out.println(solution.isValid("{[]}"));
        System.out.println(solution.isValid("([)]"));
    }
}
