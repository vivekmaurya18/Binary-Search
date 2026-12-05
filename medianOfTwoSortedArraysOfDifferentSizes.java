/*
//==========================Brute Approach===========================

import java.util.ArrayList;
import java.util.List;
class medianOfTwoSortedArraysOfDifferentSizes {
    public static double medianBrute(int[] arr1, int[] arr2) {
        List<Integer> arr3 = new ArrayList<>();
        int n1 = arr1.length, n2 = arr2.length;
        int i = 0, j = 0;

        while (i < n1 && j < n2) {
            if (arr1[i] < arr2[j]) {
                arr3.add(arr1[i++]);
            } else {
                arr3.add(arr2[j++]);
            }
        }

        while (i < n1) arr3.add(arr1[i++]);
        while (j < n2) arr3.add(arr2[j++]);

        int n = n1 + n2;
        if (n % 2 == 1) {
            return (double) arr3.get(n / 2);
        }

        return ((double) arr3.get(n / 2) + (double) arr3.get(n / 2 - 1)) / 2.0;
    }
    public static void main(String[] args){
        int[] arr1={1,3,4,7,10,12};
        int[] arr2={2,3,6,15};
        System.out.println(medianBrute(arr1, arr2));
    }
}



//============================Better Approach=========================

public class medianOfTwoSortedArraysOfDifferentSizes {
    public static double medianBetter(int[] arr1, int[] arr2) {
        int n1 = arr1.length, n2 = arr2.length;
        int n = n1 + n2;
        int ind2 = n / 2;
        int ind1 = ind2 - 1;
        int cnt = 0;
        int ind1el = -1, ind2el = -1;

        int i = 0, j = 0;
        while (i < n1 && j < n2) {
            if (arr1[i] < arr2[j]) {
                if (cnt == ind1) ind1el = arr1[i];
                if (cnt == ind2) ind2el = arr1[i];
                cnt++;
                i++;
            } else {
                if (cnt == ind1) ind1el = arr2[j];
                if (cnt == ind2) ind2el = arr2[j];
                cnt++;
                j++;
            }
        }

        while (i < n1) {
            if (cnt == ind1) ind1el = arr1[i];
            if (cnt == ind2) ind2el = arr1[i];
            cnt++;
            i++;
        }

        while (j < n2) {
            if (cnt == ind1) ind1el = arr2[j];
            if (cnt == ind2) ind2el = arr2[j];
            cnt++;
            j++;
        }

        if (n % 2 == 1) {
            return (double) ind2el;
        }

        return ((double) ind1el + (double) ind2el) / 2.0;
    }
    public static void main(String[] args){
        int[] arr1={1,3,4,7,10,12};
        int[] arr2={2,3,6,15};
        System.out.println(medianBetter(arr1, arr2));
    }
}

*/

//=============================>>>>>>>>>>>>>>>>>>>>Optimal Solution<<<<<<<<<<<<<<<<<<<<=============================

class medianOfTwoSortedArraysOfDifferentSizes{
    public static double median(int[] arr1,int[] arr2){
        int n1=arr1.length;
        int n2=arr2.length;

        if (n1 > n2) {
            return median(arr2, arr1);
        }

        int low=0;
        int high=n1;

        int left=(n1+n2+1)/2;
        int n=n1+n2;

        while(low<=high){
            int mid1=low+(high-low)/2;
            int mid2=left-mid1;

            int l1 = (mid1 > 0) ? arr1[mid1 - 1] : Integer.MIN_VALUE;
            int l2 = (mid2 > 0) ? arr2[mid2 - 1] : Integer.MIN_VALUE;
            int r1 = (mid1 < n1) ? arr1[mid1] : Integer.MAX_VALUE;
            int r2 = (mid2 < n2) ? arr2[mid2] : Integer.MAX_VALUE;

            if(l1<=r2 && l2<=r1){
                if(n %2==1){
                    return Math.max(l1,l2);
                }
                return ((double) Math.max(l1,l2) + Math.min(r1,r2))/2.0;
            }
            else if(l1>r2){
                high=mid1-1;
            }
            else{
                low=mid1+1;
            }
        }
        return 0.0;
    }
    public static void main(String[] args){
        int[] arr1={1,3,4,7,10,12};
        int[] arr2={2,3,6,15};

        System.out.println(median(arr1, arr2));
    }
}