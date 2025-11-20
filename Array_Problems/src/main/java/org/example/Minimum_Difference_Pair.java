package org.example;

import java.util.Arrays;

public class Minimum_Difference_Pair {

    public static void main(String[] args) {

        int []arr = {2,4,6,7,9};
        System.out.println(minimum_difference(arr));

    }

    public static int minimum_difference(int[] arr){
        Arrays.sort(arr);

        int n = arr.length;
        int min = arr[n-1] ;

        for (int i =1 ; i<n ; i++){
            if(arr[i]-arr[i-1] < min){
                min = arr[i]-arr[i-1];
            }
        }
        return min;
    }
}
