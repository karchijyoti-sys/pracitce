package maps;

import java.util.HashMap;
import java.util.Map;

public class MapsExample {
	public static String[] allSwap(String[] strings) {
		  Map<Character,Integer> map=new HashMap<>();
		  String[] res=new String[strings.length];
		  for(int i=0;i<strings.length;i++)
		  {
		    char ch=strings[i].charAt(0);
		    if(map.containsKey(ch))
		    {
		       res[map.get(ch)]=strings[i];
		       res[i]=strings[map.get(ch)];
		       map.remove(ch);
		    	 
		    
		    }else
		    {
		      map.put(ch,i);
		    }
		    
		   for(Map.Entry<Character,Integer> entry:map.entrySet())
		   {
			   res[entry.getValue()]=strings[entry.getValue()];
		   }
		    
		  }
		 
		  
		  return res;
		}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] str= {"ax", "bx", "cx", "cy"};
		String[] res=MapsExample.allSwap(str);
		for(String s:res) {
		System.out.println(s);
		}
	}

}
