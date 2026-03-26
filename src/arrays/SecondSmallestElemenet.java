package arrays;

public class SecondSmallestElemenet {
	public static void m1(int[] arr)
	{
		int min=Integer.MAX_VALUE;
		int secondMin=Integer.MAX_VALUE;
		boolean flag=false;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]<min)
			{
				if(min != Integer.MAX_VALUE)
				{
					secondMin=min;
					flag=true;
				}
				min=arr[i];
			}else if(arr[i] > min && arr[i] < secondMin )
			{
				secondMin=arr[i];
				flag=true;
			}
		}
		if(!flag)
		{
			System.out.println("second smallest is not found");
		}else
		{
			System.out.println("second smallest is "+secondMin);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  int[] res= {1,2,3,4,1};
  m1(res);
	}

}
