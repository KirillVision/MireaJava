package Mirea_java.Zadanie_3;

public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();

        // Пример 1
        int[] prices1 = {7, 1, 5, 3, 6, 4};
        System.out.println("Цены: [7,1,5,3,6,4]");
        System.out.println("Максимальная прибыль: " + solution.maxProfit(prices1));
        System.out.println("Ожидаемый результат: 5");
        System.out.println("----------");

        // Пример 2
        int[] prices2 = {7, 6, 4, 3, 1};
        System.out.println("Цены: [7,6,4,3,1]");
        System.out.println("Максимальная прибыль: " + solution.maxProfit(prices2));
        System.out.println("Ожидаемый результат: 0");
        System.out.println("----------");
    }
}
