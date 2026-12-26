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
    static Set<List<Integer>> Foursum3(int[] ary,int target){
        Set<List<Integer>> answer=new HashSet<>();
        int n=ary.length;
        Arrays.sort(ary);
        for (int i=0;i<n;i++){
            if(i>0&&ary[i]==ary[i-1]) continue;
            for (int j=i+1;j<n;j++){
                if(j>i+1&&ary[j]==ary[j-1]) continue;
                int k=j+1;
                int l=n-1;

                while (k<l){
                    int sum=ary[i]+ary[j]+ary[k]+ary[l];
                    if(sum<target){
                        k++;
                        while (k<l&&ary[k]==ary[k-1]) k++;

                    } else if (sum>target) {
                        l--;
                        while (k<l&&ary[l]==ary[l+1]) l--;
                    }else {
                        List<Integer> temp=new ArrayList<>();
                        temp.add(ary[i]);
                        temp.add(ary[j]);
                        temp.add(ary[k]);
                        temp.add(ary[l]);
                        answer.add(temp);
                        k++;
                        l--;
                        while (k<l&&ary[k]==ary[k-1]) k++;
                        while (k<l&&ary[l]==ary[l+1]) l--;
                    }
                }
            }
        }
        return answer;
    }

    static void main() {
        int[] ary={1,2,3,4,5,6,7,3,5,2,7,9,5};
        System.out.println(Foursum1(ary,8));
        System.out.println(Foursum2(ary,8));
        System.out.println(Foursum3(ary,8));
    }
}
