package dsa.Arrays;

import java.util.ArrayList;
import java.util.List;

public class PascalTri {
    //**
  //                 1
      //       1           1
    //      1      2     2      1
     //   1     3     4      3      1
  //  1       4     7     7      4       1
    //
    static int ncr(int n,int r){
        int res=1;
        for(int i=0;i<r;i++){
            res=res*(n-i);
            res=res/(i+1);
        }
        return res;
    }
    static int pascal_element(int row,int col){
        return ncr(row-1,col-1);
    }
    static void pascal_row(int row){
        for (int i=1;i<=row;i++){
            System.out.print(pascal_element(row,i)+" ");
        }
    }
    static List<Integer> pascal_row_2(int row){
        List<Integer> ans=new ArrayList<>();
//        System.out.print(ans+" ");
        int temp=1;
        ans.add(temp);
        for (int i=1;i<row;i++){
            temp=temp*(row-i);
            temp=temp/i;
            ans.add(temp);
        }
        return ans;
    }
    static List<List<Integer>> pascal_triangle(int rows){
        List<List<Integer>> ans=new ArrayList<>();
        for(int row=1;row<=rows;row++){
            List<Integer> temp=new ArrayList<>();
            for (int col=1;col<=row;col++){
                temp.add(pascal_element(row,col));
            }
            ans.add(temp);
        }
        return ans;
    }
    static List<List<Integer>> pascal_triangle_print(int rows){
        List<List<Integer>> ans=new ArrayList<>();
       for (int i=1;i<=rows;i++){
           ans.add(pascal_row_2(i));

       }
       return ans;
    }

    static void main() {
        System.out.println(ncr(5,3));
        System.out.println(pascal_element(5,3));
        pascal_row(6);
        System.out.println();
        pascal_row_2(6);
        System.out.println(pascal_triangle(6));
        pascal_triangle_print(6);
    }
}
