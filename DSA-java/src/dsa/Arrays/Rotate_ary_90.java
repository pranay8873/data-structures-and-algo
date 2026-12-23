package dsa.Arrays;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Rotate_ary_90 {
    static int[][] rotate(int[][] ary){
        int n= ary[0].length;
        int[][] ans=new int[n][n];
        for(int i=0;i<n;i++){
            for (int j=0;j<n;j++){
                ans[j][n-1-i]=ary[i][j];
            }
        }
        return ans;
    }
    static int[][] rotate2(int[][] ary){
        int n=ary[0].length;
        for(int i=0;i<n;i++){
            for (int j=i+1;j<n;j++){
                    int temp=ary[i][j];
                    ary[i][j]=ary[j][i];
                    ary[j][i]=temp;

            }
        }
        // reverse
        int first=0;
        int last=ary[0].length-1;
        for(int i=0;i<n;i++){
            for (int j=0;j<n;j++){
                while(first<last){
                    int temp=ary[i][first];
                    ary[i][first]=ary[i][last];
                    ary[i][last]=temp;
                    first+=1;
                    last-=1;
                }
            }
            first=0;
            last=n-1;
        }
        return ary;
    }

    static void main() {
        int[][] arr={
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        System.out.println(Arrays.deepToString(rotate(arr)));
        System.out.println(Arrays.deepToString(rotate2(arr)));
    }
}
