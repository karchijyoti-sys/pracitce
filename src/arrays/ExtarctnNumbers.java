package arrays;

import java.util.ArrayList;
import java.util.List;

public class ExtarctnNumbers {

	public static List<Integer> extractnums(String[] str,int n)
	{
		List<Integer> li=new ArrayList<>();
		for(String s:str)
		{
			if(isdigit(s))
			{
				li.add(Integer.parseInt(s));
			}
				
			
		}
		return li;
	}

	public static boolean isdigit(String s) {
		char[] ch = new char[s.length()];
		for (int i = 0; i < s.length(); i++) {
			ch[i] = s.charAt(i);
			if (!Character.isDigit(ch[i])) {
               return false;
			}

		}
		return true;

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          String[] str= {"abc","1","2","afd","5"};
          List<Integer> st=extractnums(str,str.length);
          System.out.println(st);
          
	}

}
