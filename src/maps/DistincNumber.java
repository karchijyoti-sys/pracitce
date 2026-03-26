package maps;

import java.util.HashSet;
import java.util.Set;

/*
 * 
 * Problem Description
You are given a list of n integers, and your task is to calculate the number of distinct values in the list.

Input format
The first input line has an integer n: the number of values.

The second line has n integers x1,x2,…,xn.

Output format
Print number of distinct values in the list.

Sample Input 1
5

2 3 2 2 3

Sample Output 1
2

Explanation
There are two distinct values in the list which are 2 and 3.

Constraints
1 <= n <= 2*10^5

1 <= xi <= 10^9

Crio Methodology - Problem Approach
Brainstorm some approaches for solving the problem before viewing the video
 */
public class DistincNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] i= {2,3,4,2,2,2};
		System.out.println(DistinctNumbersBasic(6,i));

	}
	
	  static int DistinctNumbersBasic(int n,int nums[])
	  {
		  Set<Integer> set=new HashSet<>();
		  for(int res:nums)
		  {
			  set.add(res);
		  }
		  return set.size();
	  }

}
