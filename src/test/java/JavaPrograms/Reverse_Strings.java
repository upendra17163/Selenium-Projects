package JavaPrograms;

public class Reverse_Strings {

	public static void main(String[] args) {
		
	String str =  "Sivajampala_Upendra";
	String rev = "";
	
	System.out.println(str.length());
	
	for(int i = str.length()-1; i>=0; i--) {
		
		rev= rev+str.charAt(i);
		
		
	}
	
	 System.out.println("Original String: "+ str);
	 System.out.println("Reversed String: "+ rev);
		
}
}