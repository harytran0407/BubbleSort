/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bubblesort;

/**
 *
 * @author ADMIN
 */
public class BubbleSort {

    public void bubbleSort(int[] arr){
        int n=arr.length;
        boolean swap=false;
        //sắp xếp so sánh từng cặp phần tử liền kề,rồi hoán đổi nếu phần tử trước lớn hơn phần tử sau
        for (int i=0;i<n;i++){
            swap=false;
            for (int j=0;j<n-i-1;j++){
                if (arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    swap=true;
                }
            }
            if (!swap) break;
        }
    }
    
}
