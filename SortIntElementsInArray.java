package learningJava;

import java.util.Arrays;

public class SortIntElementsInArray
{

	public static void main(String[] args) {
		int c[]= {10,70,30,60,80,50};
		System.out.println(Arrays.toString(c));//prints elements in array
		Arrays.sort(c);//sorts elements in array
		System.out.println(Arrays.toString(c));
	}

}
