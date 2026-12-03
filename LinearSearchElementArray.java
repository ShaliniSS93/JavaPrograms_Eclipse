package learningJava;

public class LinearSearchElementArray {

	public static void main(String[] args) {
		int a[]= {10,20,30,40,50,60};
		int search_element=50;
		boolean status=false;
		for(int x:a)// can also write as- for(int i=0;i<a.length;i++)
		{
			if(x==search_element) // can also write as- if(a[i]==search_element)
			{
				System.out.println("Element found- "+ x);
				status=true;
				break;
			}
		}
		
		if(status==false)
		{
			System.out.println("Element not found");
		}

	}

}
