package arrays;

public class reverseArray {

	  public static int[] m1(int[] arr,int n)
	  {
		  int left=0;
		  int right=n-1;
		  while(left<right)
		  {
			  int temp=arr[left];
			 arr[left]=arr[right];
			 arr[right]=temp;
			 left++;
			 right--;
		  }
		  return arr;
		  
	  }
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int[] res= {1,2,3,4,5};
       int[] arr=m1(res,5);
       for(int i=0;i<arr.length;i++)
       {
    	   System.out.println(arr[i]);
       }
	}

}
