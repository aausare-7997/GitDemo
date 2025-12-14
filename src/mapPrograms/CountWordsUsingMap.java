package mapPrograms;

import java.util.HashMap;

public class CountWordsUsingMap {

	public static void main(String[] args) {
		String text = "apple banana apple orange banana apple";
		HashMap<String, Integer> map = new HashMap<String, Integer>();

		// count all words
		for (String word : text.split(" ")) {
			map.put(word, map.getOrDefault(word, 0) + 1);
		}
		System.out.println(map);
		map.clear();
		
		//Get Count of only Single Word
		for (String word : text.split(" ")) {
			if (word.equalsIgnoreCase("banana")) {
				map.put(word, map.getOrDefault(word, 0) + 1);
			}
		}
		System.out.println(map);
	}

}
