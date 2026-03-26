package arrays;

import java.util.Arrays;

public class KthSmallestElement {
   public static void m1(int[] res,int k)
   {
	   Arrays.sort(res);
	   int count=1;
	   if(k==1)
	   {
		   System.out.println("1 st smallest element is : "+res[0]);
	   }
	   for(int i=1;i<res.length-1;i++)
	   {
		   if(res[i] != res[i-1])
		   {
			  count++; 
		   }
		   if(count == k)
		   {
			   System.out.println(k+" smallest element is :"+res[i]);
		   }
	   }
   }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
     int[] res= {7,10,4,3,20,15};
     m1(res,3);
	}

}
