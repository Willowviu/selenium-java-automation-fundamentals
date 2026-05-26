import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CoreJavaBrushUp2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int[] arr2 = {1,2,4,5,6,7,8,9,10,122};
		
		//Ahora queremos pintar solo los multiplos de 2
		
		for(int i=0;i<arr2.length;i++)
		{
			if (arr2[i] % 2 == 0)
			{	
			//System.out.println(arr2[i]);
			break;
			}
			else
			{
			//System.out.println(arr2[i] +" is not multiple of 2");	
			}	
		}	
		
		ArrayList<String> a = new ArrayList<String>();
		// If you want to access any methods present in the class, you've to create object of that class 
		// You can access methods of the class by calling: object.method
		
		a.add("Lula");
		a.add("Gordon");
		a.add("Fran");
		a.add("Sun");
		a.add("Love is in the air");
		System.out.println(a.get(0));
		
		for(int i=0;i<a.size();i++)
		{
			System.out.println(a.get(i));
		}
		System.out.println("*************************************");
		for( String val :a)
		{
			System.out.println(val);
		}
	
		//item is present in Arraylist	
		System.out.println(a.contains("Lula"));
		String[] name = {"lula","fran","gordon","sun"};
		List<String> nameArrayList = Arrays.asList(name);
		nameArrayList.contains("fran");
	
	
	
	
	
	
	}

}
