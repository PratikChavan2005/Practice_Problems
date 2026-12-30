package org.example;

import java.util.ArrayList;
import java.util.List;

public class KthSubSequence {
    public static List<List<Integer>> getSubSequence(int index , int[] arr ,int sum , List<Integer> list , List<List<Integer>> result,int target){
        int n = arr.length;

            if(index==n){
                if(sum==target){
                    result.add(new ArrayList<>(list));

                }
                return result;
            }

                list.add(arr[index]);
                sum=sum+arr[index];
                getSubSequence(index+1,arr,sum,list,result,target);
                list.remove(list.size()-1);
                sum=sum-arr[index];
                getSubSequence(index+1,arr,sum,list,result,target);


        return result;
    }
    public static void main(String[] args){
        int[] arr = {1,2,3,4};
        int sum = 0;
        List<Integer> list = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        result = getSubSequence(0, arr,sum, list , result,4);
        System.out.println(result);
    }
}
