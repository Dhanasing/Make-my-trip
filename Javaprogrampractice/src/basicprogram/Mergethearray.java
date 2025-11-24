package basicprogram;

import java.lang.reflect.Array;
import java.util.Arrays;

@SuppressWarnings("unused")
public class Mergethearray {

	public static void main(String[] args) {
		int a[]= {23,45,67};
		int b[]= {22,33,44};
		int c=a.length+b.length;
		int[] d= new int[c];
		System.arraycopy(a, 0, d, 0, a.length);
		System.arraycopy(b, 0, d, a.length, b.length);
		System.out.println(Arrays.toString(d));
		

	}

}
