package z_Demo;

import java.lang.reflect.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class Test2 
{
	
	public static void main(String[] args) throws Exception 
	{
		
		/**accessing private properties of class by REFLECTION***/
		
		/*
		 * Test t= new Test();
		 * 
		 * Field field=Test.class.getDeclaredField("msg");
		 * 
		 * field.setAccessible(true); System.out.println(field.get(t));
		 * 
		 * 
		 * 
		 * Method me = Test.class.getDeclaredMethod("m1");
		 * 
		 * me.setAccessible(true);
		 * 
		 * me.invoke(t);
		 */
		
		/******************************************************************************/
		
		// new Test().new InnerClss().m2();
		
		/******************************************************************************/
		
		
		
		/*
		 * List<String> list = new ArrayList<String>();
		 * 
		 * list.add("tejas");
		 * 
		 * list.add("gaware");
		 * 
		 * 
		 * 
		 * 
		 * for(String li : list) {
		 * 
		 * System.out.println(li);
		 * 
		 * list.add("nashik");
		 * 
		 * }
		 */
		
		
		CopyOnWriteArrayList<String> lii= new CopyOnWriteArrayList<>();
		
		lii.add("te");
		lii.add("gawar");
		
		
		
		for(String ss : lii)
		{
			System.out.println(ss);
			
			lii.add("nass");
			
		}
		
		
		System.out.println(lii);
		
		
		
		
		Map mp = new ConcurrentHashMap();
		
		mp.put("tejas", "name");
		
		mp.put("gaware", "surname");
		
		
		
		mp.forEach((key, value)-> {
			System.out.println(key +"   "+ value);
			
			mp.put("nash", "hometown");
		});
		
		
		
	}

}
