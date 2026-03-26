/*
 * Primitive Data Types
 * 
 * byte 1byte Byte
 * short 2byte Short
 * int 4byte Integer
 * long 8byte Long
 * float 4byte Float
 * double 8byte Double
 * char 1byte Character
 * boolean true/false Boolean
 * 
 * */

package com.core;

import java.util.Scanner;

public class Sample {

	static public void main(String[] tops) {
		int a,b,c;
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter A : ");
		a=sc.nextInt();
		System.out.print("Enter B : ");
		b=sc.nextInt();
		c=a+b;
		System.out.println("Addition : "+c);
	}
}
