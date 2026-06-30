package z_Demo;

public class Test 
{
	
	private String msg ="welcome";

	
	private void m1()
	{
		System.out.println("test class method");
	}
	
	
	class InnerClss
	{
		
		
		void m2()
		{
			System.out.println(msg);
			
			m1();
		}
		
		
	}
	
	
}
