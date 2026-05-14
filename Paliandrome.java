package com.codinground;

public class Paliandrome {
    public static void main(String[]args){
        String str="madam";
        String rev="";
        for (int i=str.length()-1;i>=0;i--){
            rev=rev+str.charAt(i);
        }
        if(str.equals(rev)){
            System.out.println("Paliandrome");
        }
        else{
            System.out.println("Not paliandrome");
        }
    }
}
