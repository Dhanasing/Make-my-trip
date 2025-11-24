package basicprogram;

public class FindUniqueElement {

	public static void main(String[] args) {
		int a[]= {25,56,77,88};
		int b[]= {25,65,77,99,45,65};
		for(int c=0;c<a.length;c++)
		{
			boolean check=false;
			for(int d=0;d<a.length;d++)
			{

				if(a[c]==b[d])
				{
					check=true;
					break;
				}



			}
			if(!check)
			{
				System.out.println(a[c]);
			}
		}
	}
}




