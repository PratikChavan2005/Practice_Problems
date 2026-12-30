package org.example;

import java.util.ArrayList;
import java.util.List;

public class SubSequences {
    public static List<List<Integer>> subSeq(int index,
                                             int[] arr,
                                             List<Integer> list ,
                                             List<List<Integer>> result){
        int n = arr.length;
        if(index==n) {
            result.add(new ArrayList<>(list));
             return result;
        }
        list.add(arr[index]);
        subSeq(index+1,arr,list,result);
        list.remove(list.size()-1);
        subSeq(index+1,arr,list,result);
        return result;

    }
    public static void main(String[] args){
        int[] arr = {1,2,3};
        List<Integer> list = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        result =subSeq(0,arr , list , result);
        System.out.println(result);

    }
}
