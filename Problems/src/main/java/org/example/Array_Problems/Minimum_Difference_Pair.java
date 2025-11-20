
package org.example.Array_Problems;

import java.util.Arrays;

public class Minimum_Difference_Pair {

    public static void main(String[] args) {

        int []arr = {2,4,6,8,10};
//        System.out.println(minimum_difference(arr));
        parent p = new child();
        System.out.println(p.a);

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
class parent{
    int a=20;
}
class child extends parent{
    int a=10;

}

