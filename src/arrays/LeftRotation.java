package arrays;

public class LeftRotation {
	
	public static int[] leftrotaion(int[] arr,int n)
	{
		int temp=arr[0];
		for(int i=1;i<n;i++)
		{
			
			arr[i-1]=arr[i];
		}
		arr[n-1]=temp;
		return arr;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,2,3,4,5};
		int[] res=leftrotaion(arr,arr.length);
		for(int a:res)
		{
			System.out.print(a);
		}

	}

}
