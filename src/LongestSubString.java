import java.util.HashMap;

public class LongestSubString {

	public static void main(String[] args) {
		String str = "xyzzyspqr";
		HashMap<Character, Integer> map = new HashMap<>();
		int start = 0, maxLength = 0, startIndex = 0;
		for (int i = 0; i < str.length(); i++) {
			char c = str.charAt(i);
			if (map.containsKey(c) && map.get(c) >= start) {
				start = map.get(c) + 1; // move start
			}
			map.put(c, i);
			
			if (i - start + 1 > maxLength) {
				maxLength = i - start + 1;
				startIndex = start;
			}
		}
		String longestSubstring = str.substring(startIndex, startIndex + maxLength);
		System.out.println("Longest substring without repeating characters: " + longestSubstring);
	}
}
