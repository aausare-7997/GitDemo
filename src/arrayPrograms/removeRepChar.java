package arrayPrograms;

import java.util.*;
import java.util.Map.Entry;

public class removeRepChar {

	public static void main(String[] args) {
		String[] str = {"abc", "abbc","aabc","abcc"};
		//output abc,ac,bc,ab
		List<String> str1 =new ArrayList<>();
		HashMap<Character,Integer> map = new HashMap<>();
		
		for(String word : str) {
			String temp="";
			for(int i=0;i<word.length();i++) {
				
				map.put(word.charAt(i), map.getOrDefault(word.charAt(i), 0)+1);				
			}
			System.out.println(map);
			for(Entry<Character,Integer> entry : map.entrySet()) {
				if(entry.getValue()<2) {
					temp=temp+entry.getKey();
				}
			}
			str1.add(temp);
			map.clear();
			
		}
		System.out.println(str1);
	}

}
