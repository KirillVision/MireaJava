package Mirea_java.Zadanie_2;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();

        // Пример 1
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int[] nums2 = {2, 5, 6};
        int m = 3, n = 3;

        System.out.println("До объединения:");
        System.out.println("nums1: " + Arrays.toString(nums1));
        System.out.println("nums2: " + Arrays.toString(nums2));

        solution.merge(nums1, m, nums2, n);

        System.out.println("После объединения:");
        System.out.println("nums1: " + Arrays.toString(nums1));
        System.out.println("---");

        // Пример 2
        int[] nums1_2 = {1};
        int[] nums2_2 = {};
        m = 1; n = 0;

        System.out.println("До объединения:");
        System.out.println("nums1: " + Arrays.toString(nums1_2));
        System.out.println("nums2: " + Arrays.toString(nums2_2));

        solution.merge(nums1_2, m, nums2_2, n);

        System.out.println("После объединения:");
        System.out.println("nums1: " + Arrays.toString(nums1_2));
        System.out.println("---");

        // Пример 3
        int[] nums1_3 = {0};
        int[] nums2_3 = {1};
        m = 0; n = 1;

        System.out.println("До объединения:");
        System.out.println("nums1: " + Arrays.toString(nums1_3));
        System.out.println("nums2: " + Arrays.toString(nums2_3));

        solution.merge(nums1_3, m, nums2_3, n);

        System.out.println("После объединения:");
        System.out.println("nums1: " + Arrays.toString(nums1_3));
    }
}
