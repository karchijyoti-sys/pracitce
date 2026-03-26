package arrays;

public class Duplicates {

	public static int removeDuplicates(int[] nums) {
        int count=0;
        for(int i=0;i<nums.length;i++)
        {
            if(i<nums.length-1 && nums[i]==nums[i+1])
            {
                continue;
            }else{
               nums[count]=nums[i];
               count++;

            }
        }
        return count;
    }
	
	 public static int removeElement(int[] nums, int val) {
	       int count=0;
	       for(int i=0;i<nums.length;i++)
	       {
	    	   if(nums[i]!=val)
	    	   {
	    		  nums[count]=nums[i]; 
	    		  
	    		  count++;
	    	   }
	    	   else
	    	   {
	    		   continue;
	    	   }
	       }
	       
	        return count;
	    }
	 public static int[] plusOne(int[] digits) {
		 
	      String str="";
	      for(int i=0;i<digits.length;i++)
	      {
	        str+=digits[i];
	      }
	      Long l=Long.parseLong(str);
	      l++;
	      System.out.println(l);
	      String s=String.valueOf(l);
	      System.out.println(s.length());
	      int[] digits1=new int[s.length()];
	      for(int i=0;i<s.length();i++)
	      {
	    	 
	        int j=Integer.parseInt(s.substring(i,i+1));
	        digits1[i]=j;
	      }

	        return digits1;
	    }	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] res= {7,2,8,5,0,9,1,2,9,5,3,6,6,7,3,2,8,4,3,7,9,5,7,7,4,7,4,9,4,7,0,1,1,1,7,4,0,0,6};
		int[] count=plusOne(res);
		for(int i=0;i<count.length;i++)
		{
			System.out.println(count[i]);
		}

	}

}
