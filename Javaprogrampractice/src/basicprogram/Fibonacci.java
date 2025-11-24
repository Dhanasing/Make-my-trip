package basicprogram;



public class Fibonacci {

	public static void main(String[] args) {
		int a=0;
		int b=1;
		int c;
		int count=50;
		System.out.println(a);
		System.out.println(b);
		for(int d=0;a<=count;d++)
		{
			c=a+b;
			System.out.println(c);
			a=b;
			b=c;
			
		}
		

	}

}
