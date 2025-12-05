package h2;


import java.util.Arrays;

public class H2_main {

    public static void main(String[] args) {
        
    	int[] a1 = {2, 7, 1, 9};
        int[] b1 = {5, 6, 7};
        int start1 = 2; 
        int end1 = 4;  
        
        System.out.println("Test 1: " + Arrays.toString(change(a1, b1, start1, end1)));
        
        
        int[] a2 = {2, 7, 1, 9};
        int[] b2 = {2, 7, 1, 9};
        int start2 = 2;
        int end2 = 4;
        
        System.out.println("Test 2: " + Arrays.toString(change(a2, b2, start2, end2)));

        
        int[] a3 = {2, 7, 1, 9};
        int start3 = 3;
        int end3 = 2;
        System.out.println("Test 3: " + Arrays.toString(change(a3, a3, start3, end3)));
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