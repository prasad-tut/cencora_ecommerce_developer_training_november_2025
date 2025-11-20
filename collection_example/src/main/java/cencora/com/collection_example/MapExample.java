package cencora.com.collection_example;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

public class MapExample {

	public static void main(String[] args) {
		Map<Integer, String>bookMap;
		//bookMap=new HashMap<>();
		//bookMap=new LinkedHashMap<>();
		bookMap=new TreeMap<>();
		
		bookMap.put(101, "Harry Potter");
		bookMap.put(120, "Da Vinci Code");
		bookMap.put(115, "Java programming");
		bookMap.put(115, "Adv Java programming");
		
		//System.out.println(bookMap);
		//System.out.println(bookMap.get(115));
		
//		Set<Integer> keys=bookMap.keySet();
//		for(Integer key : keys)
//			System.out.println(key+" "+bookMap.get(key));
		
		Set<Entry<Integer, String>>entries=bookMap.entrySet();
		for(Entry<Integer, String>entry: entries)
			System.out.println(entry.getKey()+" "+entry.getValue());
	}

}
