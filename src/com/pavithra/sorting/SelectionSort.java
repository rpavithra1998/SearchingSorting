package com.pavithra.sorting;

import java.util.Arrays;

/*

 */
class Solution {
    void selectionSort(int[] arr) {

        int n=arr.length;
        for(int i=0;i<n-1;i++){
            int minIndex=i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[minIndex]) minIndex=j;
            }

            int temp=arr[minIndex];
            arr[minIndex]=arr[i];
            arr[i]=temp;
        }
    }
}

public class SelectionSort {
    public static void main(String[] args) {

        Solution solution = new Solution();
        int[] arr = {4, 1, 3, 9, 7};
        solution.selectionSort(arr);
//        for(int num:arr){
//            System.out.print(num);
//        }
        System.out.println(Arrays.toString(arr));
    }
}
