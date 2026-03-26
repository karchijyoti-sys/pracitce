package arrays;

public class MaxMin {
	
	public static int max(int[] arr)
	{
		int max=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i] > max)
			{
				max=arr[i];
			}
		}
		return max;
	}
	public static int min(int[] arr)
	{
		int min=Integer.MAX_VALUE;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i] < min)
			{
				min=arr[i];
			}
		}
		return min;
	}
	public static void m1(int[] arr,int n)
	{
		int maxvalue=max(arr);
		int minvalue=min(arr);
		System.out.println("max value in the array is "+maxvalue);
		System.out.println("max value in the array is "+minvalue);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] res= {1,2,2,3,4,5};
		m1(res,6);

	}

}
