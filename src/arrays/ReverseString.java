package arrays;

public class ReverseString {
	
	public static String m1(String str)
	{
		char[] ch=str.toCharArray();
		int low=0;
		int high=str.length()-1;
		
		while(low<=high)
		{
			char first=ch[low];
			ch[low]=ch[high];
			ch[high]=first;
			low++;
			high--;
		}
		return String.valueOf(ch);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       System.out.println(m1("hello"));
	}

}
