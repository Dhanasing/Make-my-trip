package basicprogram;

public class Commonelement {

	public static void main(String[] args) {
		int a[]= {12,13,14,15,16};
		int b[]= {12,18,19,15,14,13};
		for(int c=0;c<a.length;c++)
		{
			for(int d=0;d<b.length;d++)
			{
				if(a[c]==b[d])
				{
					System.out.println(a[c]);
				}
			}
		}

	}

}
