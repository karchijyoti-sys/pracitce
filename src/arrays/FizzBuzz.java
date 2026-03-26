package arrays;

public class FizzBuzz {
	
	public static void m1(int n)
	{
		for(int i=1;i<=n;i++)
		{
			if(i%3==0)
			{
				System.out.println("Fizz");
			}else if(i%5==0)
			{
				System.out.println("Buzz");
			}else
			{
				System.out.println(i);
			}
		}
	}
	
	public static int sumnatural(int n)
	{
		return n*(n+1)/2;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         m1(10);
         System.out.println(sumnatural(10));
	}

}
