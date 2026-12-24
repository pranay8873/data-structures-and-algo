package dsa.Arrays;

import java.util.*;

public class ThreeSum {
    static List<Integer> ThreeSum(int[] ary,int target){
        List<Integer> answer=new ArrayList<>();
        Set<Integer> temps=new HashSet<>();
        int n=ary.length;
        for(int i=0;i<n;i++){
            for (int j=i+1;j<n;j++){
                for (int k=j+1;k<n;k++){
                    if(ary[i]+ary[j]+ary[k]==target){
                        temps.add(i);
                        temps.add(j);
                        temps.add(k);
                        answer.addAll(temps);
                        return answer;
                    }
                }
            }
        }
        return answer;
    }
    static Set<List<Integer>> threeSum2(int[] nums, int target) {
        Set<List<Integer>> ans = new HashSet<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            List<Integer> temp=new ArrayList<>();
            for (int j=i+1;j<n;j++){
                int req=target-(nums[i]+nums[j]);
                if(temp.contains(req)){
                    int[] ary=new int[3];
                    ary[0]=nums[i];
                    ary[1]=nums[j];
                    ary[2]=req;
                    Arrays.sort(ary);
                    ans.add(Arrays.stream(ary).boxed().toList());
                }
                temp.add(nums[j]);
            }
        }
        return ans;
    }
    static Set<List<Integer>> threesum3(int[] ary,int target){
        int n=ary.length;
        Set<List<Integer>> answer=new HashSet<>();
        Arrays.sort(ary);
        for(int i=0;i<n;i++){
            int j=i+1;
            int k=n-1;
            while(j<k){
                int temp=ary[i]+ary[j]+ary[k];
                if(temp<target){
                    j++;
                    while(ary[j]==ary[j-1]) j++;
                }else if(temp>target){
                    k--;
                    while (ary[k]==ary[k+1]) k--;
                }else {
                    List<Integer> temp2=new ArrayList<>();
                    temp2.add(ary[i]);
                    temp2.add(ary[j]);
                    temp2.add(ary[k]);
                    answer.add(temp2);
                    j++;
                    k--;
                    while(j>k && (ary[j]==ary[j-1])) j++;
                    while (j>k && (ary[k]==ary[k+1])) k--;

                }
            }
        }
        return answer;
    }

    static void main() {
        int[] ary={1,2,3,4,5,3,6,11,28,16};
        System.out.println(ThreeSum(ary,9));
        System.out.println(threeSum2(ary,9));
        System.out.println(threesum3(ary,9));
    }
}
