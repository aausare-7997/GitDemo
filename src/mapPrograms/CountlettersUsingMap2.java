package mapPrograms;

import java.util.HashMap;

public class CountlettersUsingMap2 {

	public static void main(String[] args) {
		String text = "appleapxy";
		HashMap<Character, Integer> map = new HashMap<Character, Integer>();
		char[] charArray = text.toCharArray();
		// count all words
		for (char ch : charArray) {
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}
		System.out.println(map);
		map.clear();
		
		//Get Count of only Single Word
		for (char ch : charArray) {
			if (ch =='a') {
				map.put(ch, map.getOrDefault(ch, 0) + 1);
			}
		}
		System.out.println(map);
	}

}
