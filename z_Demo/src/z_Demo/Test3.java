package z_Demo;

public class Test3 {

	public static void main(String[] args) 
	{
		
		
		
		new Test3().mergeAlternately("Tejas","gaware");

		
	}
	
	public void mergeAlternately(String word1, String word2) 
	{
        
            
       StringBuilder ss = new StringBuilder();
        int counter = 0;
       while (counter < word1.length() || counter < word2.length()) 
       {

    	   if(counter < word1.length())
    	   {
    		   ss.append(word1.charAt(counter));
    	   }
    	   if(counter < word2.length())
    	   {
    		   ss.append(word2.charAt(counter));
    	   }
		
    	   counter++;
       }
       
       System.out.println(ss);
        
	}

}
