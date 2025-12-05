package h2;


import java.util.Arrays;

public class H2_main {

    public static void main(String[] args) {
        
        int[] a1 = {2, 7, 1, 9};
        int[] b1 = {5, 6, 7};
        System.out.println("Bsp 1: " + Arrays.toString(change(a1, b1, 2, 4)));
        
        int[] a2 = {2, 7, 1, 9};
        int[] b2 = {2, 7, 1, 9};
        System.out.println("Bsp 2: " + Arrays.toString(change(a2, b2, 2, 4)));

        int[] a3 = {2, 7, 1, 9};
        System.out.println("Bsp 3: " + Arrays.toString(change(a3, a3, 3, 2)));
    }

    public static int[] change(int[] a, int[] b, int start, int end) {
        
        if (end <= start) {
         return new int[0];
        }
        int vergleich = Arrays.compare(a, b);
        if (vergleich != 0) {
         return Arrays.copyOfRange(a, 0, a.length);
        }
        else {
         Arrays.sort(a);
         return Arrays.copyOfRange(a, start, end);
        }
    }
}