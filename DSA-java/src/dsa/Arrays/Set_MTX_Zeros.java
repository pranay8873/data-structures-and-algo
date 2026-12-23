package dsa.Arrays;

import java.util.Arrays;

public class Set_MTX_Zeros {
        static void markrow(int[][] arr,int row){
            for(int j=0;j<arr[0].length;j++){
                if(arr[row][j]!=0)
                 arr[row][j]=-1;
            }
        }
        static void markcol(int[][] arr,int col){
            for(int i=0;i<arr.length;i++){
                if(arr[i][col]!=0)
                 arr[i][col]=-1;
            }
        }
      static int[][] markzero(int[][] arr){
          int r=arr.length;
          int c=arr[0].length;


          for(int i=0;i<r;i++){
              for(int j=0;j<c;j++){
                  if(arr[i][j]==0){
                      markrow(arr,i);
                      markcol(arr,j);
                  }
              }
          }

          for(int i=0;i<r;i++){
              for(int j=0;j<c;j++){
                  if(arr[i][j]<0){
                      arr[i][j]=0;
                  }
              }
          }
          return arr;
      }
      static int[][] markzero2(int[][] arr){
            boolean[] row=new boolean[arr.length];
            boolean[] col=new boolean[arr[0].length];
            for(int i=0;i<arr.length;i++){
                for (int j=0;j<arr[0].length;j++){
                    if(arr[i][j]==0){
                        row[i]=true;
                        col[j]=true;
                    }
                }
            }
            for (int i=0;i< arr.length;i++){
                for (int j=0;j<arr[0].length;j++){
                    if(row[i]||col[j]){
                        arr[i][j]=0;
                    }
                }
            }
            return arr;

      }
      static int[][] markzero3(int[][] arr){
         int col0=1;
         for(int i=0;i< arr.length;i++) {
             if(arr[i][0]==0)
                 col0=0;
             for (int j = 1; j < arr[0].length; j++) {
                 if (arr[i][j] == 0) {
                     arr[0][j] = 0;
                     arr[i][0] = 0;
                 }
             }
         }
             for (int i=1;i< arr.length;i++){
                 for (int j=1;j<arr[0].length;j++){
                         if(arr[0][j]==0|| arr[i][0]==0) {
                             arr[i][j] = 0;
                         }
                 }
             }
             if(arr[0][0]==0){
                 for (int j=0;j<arr[0].length;j++){
                     arr[0][j]=0;
                 }
             }
             if(col0==0){
                 for (int i=0;i<arr.length;i++)
                     arr[i][0]=0;
             }
             return arr;
      }

    static void main() {
        int[][] arr={
                {1,2,2},
                {1,0,2},
                {1,2,3}
        };
        System.out.println(Arrays.deepToString(markzero(arr)));
        int[][] arr2={
                {1,2,2},
                {1,0,2},
                {1,2,3}
        };
        System.out.println(Arrays.deepToString(markzero2(arr2)));
        int[][] arr3={
                {1,2,2},
                {1,0,2},
                {1,2,3}
        };
        System.out.println(Arrays.deepToString(markzero3(arr3)));
    }

}
