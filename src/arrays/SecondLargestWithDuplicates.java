package arrays;

public class SecondLargestWithDuplicates {

	public static void m1(int[] arr) {
		int max = Integer.MIN_VALUE;
		int secondlargest = Integer.MIN_VALUE;
		boolean flag = false;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > max) {
				if (max != Integer.MIN_VALUE) {
					secondlargest = max;
					flag = true;
				}
				max = arr[i];

			} else if (arr[i] < max && arr[i] > secondlargest) {
				secondlargest = arr[i];
				flag = true;
			}
		}
		if (!flag) {
			System.out.println("Second alrgest is not found");
		} else {
			System.out.println("second largest is : " + secondlargest);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] res = { 5, 5, 5, 5 };
		m1(res);
	}

}
