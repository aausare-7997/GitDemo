package arrayPrograms;

import java.util.*;

public class CountOccuranceInSecq {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 4, 4, 3, 3, 9, 9, 9, 8, 8, 8, 8, 3, 3, 3, 3, 4, 4, 4, 4, 3, 3, 3 };
		HashMap<Integer, Integer> map = new HashMap<>();
		int count = 1;
		for (int i = 0; i < arr.length - 1; i++) {
			if (arr[i] == arr[i + 1]) {
				count++;
			} else {
				if (count > 2) {
					int value = map.getOrDefault(map.get(arr[i]), 0);
					if (count > value) {
						map.put(arr[i], count);
					}
				}
				count = 1;
			}
		}
		if (count > 2) {
			int value = map.getOrDefault(map.get(arr[arr.length - 1]), 0);
			if (count > value) {
				map.put(arr[arr.length - 1], count);
			}
		}
		System.out.println(map);
	}
}
