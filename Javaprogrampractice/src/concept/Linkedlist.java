package concept;

import java.util.Iterator;
import java.util.LinkedList;



public class Linkedlist {

	public static void main(String[] args) {
		LinkedList<Integer> list= new LinkedList<Integer>();
		list.add(23);
		list.add(34);
		list.add(12);
		list.add(56);
		Iterator<Integer> it=list.iterator();
		while(it.hasNext())
		{
			Integer currentelement=it.next();
			if(currentelement.equals(23))
			{
				it.remove();
				
			}
			
		}
		
		System.out.println(list);
		
	}

}
