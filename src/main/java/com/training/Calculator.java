package com.training;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    // DO NOT ADD YOUR METHOD ANYWHERE ELSE - REPLACE THE LINE BELOW WITH YOUR NEW METHOD
    // TODO: add your operation here
    public int power(int base,int exponrnt)
    {
        int result=1;
        for (int i=0;i<exponrnt;i++)
        {
            result*=base;
        }
        return result;
     public int divide (int a  ,int b ){

        return a/b ;
     }
    public int multiply(int a, int b) {
        return a * b;
    }
}
