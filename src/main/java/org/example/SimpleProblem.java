package org.example;

public class SimpleProblem {

    public static void Print(int i , int n ){

        if(i>=n){
            return ;
        }

        System.out.println(i);

        Print(i+1,n);
    }
    public static void main(String[] args){
        Print(0,5);
    }
}
