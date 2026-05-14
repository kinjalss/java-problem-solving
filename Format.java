package com.codinground;

import java.util.Scanner;

public class Format {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        String line= null;
        int x = 0;
        for (int i = 0; i < 3; i++) {
            System.out.println("===============================================");
//            System.out.println("Enter a string:");
            line = sc.next();
//            System.out.println("Enter an integer");
            x = sc.nextInt();

            System.out.printf("%-15s", line);
            System.out.printf("%16d\n", x);
        }
        System.out.println("===============================================");


//        String line = "java";
//        int x=15;
//        System.out.printf("%-15s",line);
//        System.out.printf("%16d\n",x);

    }
}
