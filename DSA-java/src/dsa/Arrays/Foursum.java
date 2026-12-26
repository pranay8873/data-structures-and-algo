package dsa.Arrays;

import java.util.*;

public class Foursum {
    static Set<List<Integer>> Foursum1(int[] ary,int target){
        Set<List<Integer>> answer=new HashSet<>();
        int n=ary.length;
        for(int i=0;i<n;i++){
            for (int j=i+1;j<n;j++){
                for (int k=j+1;k<n;k++){
                    for (int l=k+1;l<n;l++){
                        if(ary[i]+ary[j]+ary[k]+ary[l]==target){
                            List<Integer> temp=new ArrayList<>();
                            temp.add(ary[i]);
                            temp.add(ary[j]);
                            temp.add(ary[k]);
                            temp.add(ary[l]);
                            Collections.sort(temp);
                            answer.add(temp);
                        }
                    }
                }
            }
        }
        return answer;
    }
    static Set<List<Integer>> Foursum2(int[] ary,int target){
        Set<List<Integer>> answer=new HashSet<>();
        int n=ary.length;
        for (int i=0;i<n;i++){
            for (int j=i+1;j<n;j++){
                Set<Integer> stack=new HashSet<>();
                for (int k=j+1;k<n;k++){
                    List<Integer> temp=new ArrayList<>();
                    int require=target-ary[i]-ary[j]-ary[k];
                    if(stack.contains(require)){
                        temp.add(ary[i]);
                        temp.add(ary[j]);
                        temp.add(ary[k]);
                        temp.add(require);
                        Collections.sort(temp);
                        answer.add(temp);
                    }
                    stack.add(ary[k]);
                }
            }
        }
        return answer;
    }

    static void main() {
        int[] ary={1,2,3,4,5,6,7,3,5,2,7,9,5};
        System.out.println(Foursum1(ary,8));
        System.out.println(Foursum2(ary,8));
    }
}
