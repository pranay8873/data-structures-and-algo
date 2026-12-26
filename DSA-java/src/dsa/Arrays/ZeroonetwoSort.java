package dsa.Arrays;

import java.util.Arrays;

public class ZeroonetwoSort {
    static void swap(int[] ary,int i,int j){
        int temp=ary[i];
        ary[i]=ary[j];
        ary[j]=temp;
    }
    static void Sort(int[] ary){
        int n=ary.length;
        int low=0;
        int mid=0;
        int high=n-1;
        while (mid<=high){
            if(ary[mid]==0){
                swap(ary,mid,low);
                mid++;
                low++;
            } else if (ary[mid]==1) {
                mid++;
            }else {
                swap(ary,mid,high);
                high--;
            }
        }

    }

    static void main() {
        int[] ary={0,0,2,2,0,1,2,0,1};
        Sort(ary);
        System.out.println(Arrays.toString(ary));
    }
}
