package learningJava;

import java.util.Scanner;

public class TakeInputFromKeyboard {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number: "); 
		int num=sc.nextInt();
		System.out.println("Number is "+num);
		
		// for string use String city=sc.next();
    // for decimal use double num=sc.nextDouble();
	}

}
