package concept;

import java.util.HashMap;

public class Hashmap {

	public static void main(String[] args) {
		HashMap <String, Integer> map = new HashMap<>();
		map.put("Ram", 26);
		map.put("sam", 28);
		for(Integer age:map.values())
		{
			System.out.println(age);
		}

	}

}
