
public class OutOfOffice {

	public static void main(String[] args) {
		String str = "out of offce";
		int strlength = str.length();
		int count=0;
		String output ="";
		for (int i = 0; i < strlength; i++) {
			char ch = str.charAt(i);
			if(ch=='o'||ch=='O') {
				count++;
				String hash = "";
				for (int j=0; j<count;j++) {
					hash = hash+'#';
				}
				output = output + hash;
			}
			else {
				output = output + ch;
			}
		}
		System.out.println(output);
	}
}
