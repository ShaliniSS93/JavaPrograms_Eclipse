package learningJava;

import java.util.Arrays;

public class SortCharsandStringsInArray {

	public static void main(String[] args) {
		char c[]= {'D','A','B','C'};
		System.out.println("Before sorting chars-"+Arrays.toString(c));
		Arrays.sort(c);
		System.out.println("After sorting chars-"+Arrays.toString(c));
		
		String s[]= {"Naomi","Nimi","Rani","Amber","Jimmy","Barbie","Connie"};
		System.out.println("Before sorting names-"+Arrays.toString(s));
		Arrays.sort(s);
		System.out.println("After sorting names-"+Arrays.toString(s));
		
		

	}

}
