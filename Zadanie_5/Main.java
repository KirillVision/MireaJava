package Mirea_java.Zadanie_5;

public class Main {
    public static void main(String[] args) {
        RecentCounter recentCounter = new RecentCounter();
        // Примеры
        System.out.println("ping(1): " + recentCounter.ping(1));     // return 1
        System.out.println("ping(100): " + recentCounter.ping(100));   // return 2
        System.out.println("ping(3001): " + recentCounter.ping(3001));  // return 3
        System.out.println("ping(3002): " + recentCounter.ping(3002));  // return 3

    }
}
