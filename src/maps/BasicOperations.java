package maps;

import java.util.HashMap;
import java.util.Map;

public class BasicOperations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Map<Integer,Integer> map=new HashMap<>();
//		map.put(1,20);
//		map.put(2, 30);
//		map.put(4, 59);
//		map.put(5, 60);
//		
//		for(Map.Entry<Integer,Integer> entry:map.entrySet())
//		{
//			System.out.println(entry.getKey()+" "+entry.getValue());
//			//System.out.print(entry.getValue());
//		}
		
		int[] res= {20,3,4,5,5,4};
		int target=9;
		for(int i=0;i<res.length;i++)
		{
			int required=target-res[i];
			if(map.containsKey(required))
			{
				System.out.println(map.get(required)+" "+i);
				break;
			}
			map.put(res[i],i);
		}
		
			
		

	}

}
