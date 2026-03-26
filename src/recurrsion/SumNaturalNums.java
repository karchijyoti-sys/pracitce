package recurrsion;

public class SumNaturalNums {

	public static int sum(int n)
	{
		int sum=0;
		if(n==1)
		{
			sum=sum+1;
		}else if(n>1)
		{
			sum=n+sum(n-1);
		}
		return sum;
	}
	
//	public static int fibonacci(int n)
//	{
//		if(n==0) return 0;
//		if(n==1) return 1;
//		
//		
//	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
      System.out.println(sum(5));
	}

}
