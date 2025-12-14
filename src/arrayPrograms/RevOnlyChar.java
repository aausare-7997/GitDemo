package arrayPrograms;

public class RevOnlyChar {

	public static void main(String[] args) {
//		input = "^$57*abc$@";
//		output= "^$cb*a75$@";
		
		String inputStr = "^$%@zx57*abc$@";
		String outputStr = "";
		String onlychar ="";
		
		for(int i = 0; i <inputStr.length();i++) {
			if(Character.isLetterOrDigit(inputStr.charAt(i))) {
				onlychar = inputStr.charAt(i)+onlychar;
			}
		}
		
		int count = 0;
		for(int i = 0; i <inputStr.length();i++) {
			if(Character.isLetterOrDigit(inputStr.charAt(i))) {
				outputStr = outputStr + onlychar.charAt(count);
				count++;
			}
			else {
				outputStr = outputStr + inputStr.charAt(i);
			}
		}
		System.out.println(outputStr);
	}

}
