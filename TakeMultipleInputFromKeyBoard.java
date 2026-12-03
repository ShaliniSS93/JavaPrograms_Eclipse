package learningJava;

import java.util.Scanner;

public class TakeMultipleInputFromKeyBoard {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number: ");
		int num1=sc.nextInt();
		
		System.out.println("Enter second number ");
		int num2=sc.nextInt();
		
		System.out.println("Sum of 2 numbers="+(num1+num2));
		
		System.out.println("Enter your name :");
		String name=sc.next();
		System.out.println("Name: "+name);
		
		System.out.println("Enter unknown value :");
		Object value=sc.next();
		System.out.println("Value: "+value);
		
	}

}
