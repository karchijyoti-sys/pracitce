package maps;

import java.util.HashMap;
import java.util.Map;

public class MaxRepeatingWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          String[] str= {"hello","hierr","hierr","hello"};
          System.out.println(m1(4,str));
	}

	public static String m1(int n,String[] arr)
	{
		Map<String,Integer> map=new HashMap<>();
		
	    for(String res:arr)
	    {
	    	map.put(res, map.getOrDefault(res, 0)+1);
	    }
	    
	    int maxcount=0;
	    String maxvalue="";
	    for(Map.Entry<String,Integer> entry:map.entrySet())
	    {
	    	if(maxcount<entry.getValue())
	    	{
	    		maxcount=entry.getValue();
	    		maxvalue=entry.getKey();
	    	}
	    }
		return maxvalue;
	}
}
