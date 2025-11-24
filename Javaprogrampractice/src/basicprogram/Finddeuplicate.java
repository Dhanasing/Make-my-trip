package basicprogram;

public class Finddeuplicate {

	public static void main(String[] args) {
		int a[]= {23,45,67,12,54,55,44};
		int b[]= {45,12,67,87,66,99};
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
