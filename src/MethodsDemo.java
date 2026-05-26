
public class MethodsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// This space is only for execution, methods are outside this space
		
		MethodsDemo d = new MethodsDemo();
		String name = d.getData();
		System.out.println(name);
		MethodsDemo2 d1 = new MethodsDemo2();
		d1.getUserData();
		getData2();
	}

	public String getData()
	{
		System.out.println("Hello world");
		return "Sky is the limit";
	}
	
	public static String getData2()
	{
		System.out.println("Hello world");
		return "Sky is the limit";
	}
	
	
	
	
}
