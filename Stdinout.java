package com.codinground;

import java.util.Scanner;

public class Stdinout {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int i = scan.nextInt();
        double d=scan.nextDouble();
        scan.nextLine();
        String s=scan.nextLine();
//next double next line mein jata hea and jabh woh String s=scan.nextLine(); dekhta hea toh waps next line pr jata hea woh line blank chodke so we add scan.nextLine();
        // Write your code here.

        System.out.println("String: " + s);
        System.out.println("Double: " + d);
        System.out.println("Int: " + i);
    }
}
