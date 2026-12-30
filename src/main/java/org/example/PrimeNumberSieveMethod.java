package org.example;

import java.util.Arrays;

public class PrimeNumberSieveMethod {
    public static boolean[] PrimeNumber(int num){
        boolean[] prime = new boolean[num+1];
        Arrays.fill(prime,true);
        prime[0]=false;
        prime[1]=false;

        for(int i = 2 ; i*i<=num;i++){

            if(prime[i]){
                for(int j = i*i;j<=num;j+=i){
                    prime[j]=false;
                }
            }
        }
        return prime;
    }
    public static void main(String[] args){
int num = 30;
        boolean[] prime = PrimeNumber(num);
        for(int i = 2 ; i<=num;i++){
            if(prime[i]){
                System.out.println(i + " ");
            }
        }
    }
}
