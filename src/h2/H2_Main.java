package h2;

public class H2_Main {

    public static boolean compareArrays(int[] a, int[] b) {
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {1, 2, 3};
        int[] arr3 = {3, 2, 1};
        int[] arr4 = {1, 2, 2};

        System.out.println(compareArrays(arr1, arr2)); 
        System.out.println(compareArrays(arr1, arr3)); 
        System.out.println(compareArrays(arr1, arr4)); 
    }
}
