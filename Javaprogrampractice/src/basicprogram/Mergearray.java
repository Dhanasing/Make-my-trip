package basicprogram;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Mergearray {

	public static void main(String[] args) {
		Integer a[]= {25,56,76,89};
		int b[]= {55,99,23,10};
		HashSet<Integer> num = new HashSet<Integer>();
		for(int c=0;c<a.length;c++)
		{
			num.add(a[c]);
		}
		for(int d=0;d<b.length;d++)
		{
			num.add(b[d]);
		}
		
		System.out.println(num);


	}

}
