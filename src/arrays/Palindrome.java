package arrays;

public class Palindrome {
	
	public static boolean m1(String str)
	{
	
		int low=0;
		int high=str.length()-1;
		while(low<=high)
		{
			if(str.charAt(low)==str.charAt(high))
			{
				low++;
				high--;
			}else
			{
				return false;
			}
			
			
		}
		return true;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String st="121";
		System.out.println(m1(st));

	}

}
