package h3;

import java.util.Arrays;

public class H3_Main {

    public static boolean compareArraysVal(int[] a, int[] b) {
        if (a.length != b.length) {
            return false;
        }

        int[] sortedA = Arrays.copyOf(a, a.length);
        int[] sortedB = Arrays.copyOf(b, b.length);

        Arrays.sort(sortedA);
        Arrays.sort(sortedB);

        for (int i = 0; i < sortedA.length; i++) {
            if (sortedA[i] != sortedB[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {3, 2, 1};
        int[] arr3 = {1, 2, 2};
        int[] arr4 = {2, 1, 2};

        System.out.println(compareArraysVal(arr1, arr2)); 
        System.out.println(compareArraysVal(arr1, arr3)); 
        System.out.println(compareArraysVal(arr3, arr4)); 
    }
}
