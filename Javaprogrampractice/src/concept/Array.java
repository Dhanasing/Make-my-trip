package concept;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Array {

	public static void main(String[] args) {
		ArrayList<Object> list=new ArrayList<>();
		list.add("Dhanasingh");
		list.add("Dhana");
		list.add(27);
		list.add("Dhana");
		System.out.println(list);
		
       Set<String> set=new HashSet<String>();
       set.add("Sam");
       set.add("26");
       set.add("Sam");
       System.out.println(set);
       

	}

}
