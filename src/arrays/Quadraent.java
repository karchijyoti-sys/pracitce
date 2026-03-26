package arrays;

public class Quadraent {
	
	public static int m1(double a,double b)
	{
		if(a>0 && b>0) return 1;
		if(a < 0 && b<=0) return 3;
		if(a>0 && b<0) return 2;
		return 4;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      System.out.println(m1(20,4));
	}

}
