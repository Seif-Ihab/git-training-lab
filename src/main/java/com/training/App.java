package com.training;

public class App {
    public static void main(String[] args) {
        System.out.println("Welcome intern from mintor  -<Seifeldein Ehab>");
        
        Calculator calculator = new Calculator();
        // add
        System.out.println("2 + 3 = " + calculator.add(2, 3));
        // sub
        System.out.println("10 - 4 = " + calculator.subtract(10, 4));
        // divide
        System.out.println("20 / 4 " + calculator.divide(20 , 4 ));
        // power
        System.out.println("2^5 = "+calculator.power(2,5));
        // multibly
        System.out.println("4 * 5 = " + calculator.multiply(4, 5));
    }
}
