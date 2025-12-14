package mapPrograms;
import java.util.*;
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
		
		List<HashMap<String,String>> mapList = new ArrayList<>();
		
		HashMap<String,String> map4 = new HashMap<>();
		HashMap<String,String> map2 = new HashMap<>();
		HashMap<String,String> map3 = new HashMap<>();
		
		mapList.add(map2);
		mapList.add(map3);
		mapList.add(map4);
		
		map2.put("Map2Key1", "Map2Value1");
		map2.put("Map2Key2", "Map2Value2");
		map2.put("Map2Key3", "Map2Value3");
		
		map3.put("Map3Key1", "Map3Value1");
		map3.put("Map3Key2", "Map3Value2");
		
		map4.put("Map4Key1", "Map4Value1");
		
		System.out.println("MapList"+mapList);
		
		System.out.println(mapList.get(0).getOrDefault("Map2Key1", "Not Found"));
		System.out.println(mapList.get(1).getOrDefault("Map2Key1", "Not Found"));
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
