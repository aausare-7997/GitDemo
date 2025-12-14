import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class MapPractice {

	public static void main(String[] args) {
		HashMap<Object,Object> map1 = new HashMap<Object,Object>();
		map1.put("Key1", 10);
		map1.put("Key2", "Value2");
		map1.put("Key3","Value3");
		
		//How to Print HashMap 4 types
		map1.forEach((k,v)->System.out.println("key= "+k+" value= "+v));
		
		for(Entry<Object, Object> entry : map1.entrySet()) {
			System.out.println(entry.getValue()+" <-Value Key-> "+entry.getValue());
		}
		
		for(Object value : map1.values()) {
			System.out.println(value);
		}
		
		for(Object value : map1.keySet()) {
			System.out.println(value);
		}
		
		
		System.out.println("Value using fucntion = "+getMapValue(map1, "Key1"));
		putMapValue(map1, 10, 100);
		putMapValue(map1, "key4", "Value4");
		putMapValue(map1, "Bool", true);
		map1.forEach((k,v)->System.out.println("key= "+k+" value= "+v));
		System.out.println("Integer Value = "+getMapValue(map1, 10));
		
		System.out.println(map1.getOrDefault("Key10", "NotFound"));
		
	}
	
	//create function to print map data
	public static Object getMapValue(HashMap<Object, Object> map, Object key) {
		Object value = map.get(key);
		return value;
	}
	
	public static void putMapValue(HashMap<Object, Object> map, Object key, Object value) {
		map.put(key, value);
	}

}
