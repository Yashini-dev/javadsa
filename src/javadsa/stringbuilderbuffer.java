package javadsa;

public class stringbuilderbuffer {
	public static void main (String[]args) {
		StringBuilder sb = new StringBuilder("Hey");
		sb.append(" girl!!");
		sb.replace(0, 4,  "YASHU");
		sb.delete(0, 3);
		sb.reverse();
		System.out.println(sb);
	}
}
