package com.codinground;//package com.codinground;
//
//import java.util.Scanner;
//
//public class FormatRevise {
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        String line;
//        int n;
//        for(int i=0;i<3;i++){
//            line=sc.next();
//            n=sc.nextInt();
//            System.out.printf("%-15s%03d\n",line,n);
//        }
//    }
//}

import java.util.Scanner;

public class FormatRevise {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("================================");
        for(int i=0;i<3;i++){
            String s1=sc.next();
            int x=sc.nextInt();
            System.out.printf("%-15s%03d\n", s1,x);
            //Complete this line
        }
        System.out.println("================================");

    }
}