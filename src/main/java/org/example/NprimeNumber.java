package org.example;

import java.util.ArrayList;
import java.util.List;

public class NprimeNumber {
    public static boolean isPrime(int num,int N){

        if(num<2) return false;
        for(int i = 2;i*i<=num;i++){
            if(num%i==0){
                return false;
            }
        }
        return true ;
    }
    public static void main(String[] args){
        int N=11;
        List<Integer> list = new ArrayList<>();

        int num=2;
        int m = 3;
        int count=0;
        while(count<m){
            if(isPrime(num,N)){
                list.add(num);
                count++;
            }
            num++;
        }
        System.out.println(list);


    }


}
