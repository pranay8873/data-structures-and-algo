package dsa.Arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Two_sum {
    static List<Integer> twosum(int[] arr,int target){
        List<Integer> answers=new ArrayList<>();
        for (int i=0;i<arr.length;i++){
            for (int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==target){
                    answers.add(i);
                    answers.add(j);
                    return answers;
                }
            }
        }
        return answers;
    }
    static List<Integer> twosum2(int[] arr,int target){
        List<Integer> answer=new ArrayList<>();
        Map<Integer,Integer> ans=new HashMap<>();
        for (int i=0;i<arr.length;i++){
            int temp=target-arr[i];
            if(ans.containsKey(temp)){
                answer.add(i);
                answer.add(ans.get(temp));
                return answer;

            }
            ans.put(arr[i],i);
        }
        return answer;
    }

    static void main() {
        int[] arr={1,2,3,5,9,6,12};
        int target=10;
        System.out.println(twosum(arr,target));
        System.out.println(twosum2(arr,target));
    }
}
