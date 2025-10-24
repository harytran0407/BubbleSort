/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bubblesort;

/**
 *
 * @author ADMIN
 */
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 4, 3, 8, 0, 7};

        System.out.println("=== Bubble Sort Demo ===");
        System.out.println("Before sorting: " + Arrays.toString(arr));

        BubbleSort bs = new BubbleSort();
        bs.bubbleSort(arr);

        System.out.println("After sorting:  " + Arrays.toString(arr));
    }
}
