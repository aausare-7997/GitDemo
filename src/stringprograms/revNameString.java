package stringprograms;

public class revNameString {
	public static void main(String[] args) {
		String input = "My name is Shreyash Shelar";
		String output = "", output1 = "", output2 = "";
		String[] words = input.split(" ");
		for (int i = 0; i < words.length; i++) {
			String rev = "";
			if (words[i].equalsIgnoreCase("shelar")) {
				for (int j = 0; j < words[i].length(); j++) {
					rev = words[i].charAt(j) + rev;
				}
				output = output + rev + " ";
				System.out.println("rev=" + rev);
			}
			else if (words[i].equalsIgnoreCase("shreyash")) {
				output1 = output1 + words[i];
			} 
			else {
				output2 = output2 + " " + words[i];
			}
		}
		output = output + output1 + output2;
		System.out.println(output);
	}
}
