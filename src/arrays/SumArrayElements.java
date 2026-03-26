package arrays;

public class SumArrayElements {
	public static int m1(int[] arr)
	{
		int sum=0;
		for(int i=0;i<arr.length;i++)
		{
			sum+=arr[i];
		}
		return sum;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      int[] res= {2,3,4,5,6};
      System.out.println(m1(res));
	}

}
