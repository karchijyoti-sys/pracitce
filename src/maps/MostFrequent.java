8package maps;

import java.util.HashMap;
import java.util.Map;

/*
 * 
 * You are given a string which comprises lower case alphabets (a-z), upper case alphabets (A-Z), numbers, (0-9) and special characters like !,-.; etc.

You are supposed to find out which character occurs the maximum number of times and the number of its occurrence, in the given string. If two characters occur equal number of times, you have to output the character with the lower ASCII value.

For example, if your string was: aaaaAAAA, your output would be: A 4, because A has lower ASCII value than a.

Input format
Input will contain 1 line containing a string S.

Output format
You've to output two things which will be separated by a space: a) The character which occurs the maximum number of times. b) The number of its occurrence.

Sample Input 1
Statements are unique.

Sample Output 1
e 4

Explanation
e occurs 4 times.

Constraints
1 <= |S| <= 100

Crio Methodology - Problem Approach
 */
public class MostFrequent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="dfdskjfh djhdskjfh";
		Object[] arr=mostfrequent(s);
		for(Object o:arr) {
		System.out.print(o);
		}

	}
	
	public static Object[] mostfrequent(String s)
	{
		Map<Character,Integer> map=new HashMap<>();
		char[] ch=s.toCharArray();
		for(Character c:ch)
		{
			
			map.put(c,map.getOrDefault(c,0)+1);
		}
		
		int max=0;
		char maxcahr = 0;
		for(Map.Entry<Character,Integer> entry:map.entrySet())
		{
			
			if(entry.getValue() > max)
			{
				max=entry.getValue();
				maxcahr=entry.getKey();
			}
			
		}
		return new Object[]{maxcahr,max};
	}

	

}
