package arrays;

public class LeapYear {
	
	public static boolean leapyear(int n)
	{
		
		if(n%400==0)
		{
			return true;
		}else if(n%100==0)
		{
			return false;
		}else if(n%4==0)
		{
			return true;
		}
		return false;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      System.out.println(leapyear(1800));
	}

}
