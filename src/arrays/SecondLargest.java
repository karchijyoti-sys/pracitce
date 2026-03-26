package arrays;

import java.util.ServiceConfigurationError;

public class SecondLargest {
	
	public static void m1(int[] arr)
	{
		int max=arr[0],min=arr[0];
		int secondlargest=Integer.MIN_VALUE;
		int secondlowest=Integer.MAX_VALUE;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i] > max)
			{
				secondlargest=max;
				max=arr[i];
				
			}else if(arr[i] < max && arr[i] > secondlargest)
			{
				secondlargest=arr[i];
			}
				
			if(arr[i] < min)
			{
				secondlowest=min;
				min=arr[i];
				
			}else if(arr[i] > min && arr[i] < secondlowest)
			{
				secondlowest=arr[i];
			}
		}
		System.out.println(secondlargest);
		System.out.println(secondlowest);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] res= {5, 2, 8, 1, 4, 9};
     m1(res);
	}

}
