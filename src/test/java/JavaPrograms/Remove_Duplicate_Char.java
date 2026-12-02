package JavaPrograms;

public class Remove_Duplicate_Char {

	public static void main(String[] args) {
		
	String str = "tomorrow weekk";	
	String Result = "";
	
	for(int i =0; i<str.length();i++) {
		
		char ch =str.charAt(i);
		
		if(Result.indexOf(ch)== -1) {
			Result = Result + ch;
			
			
		}
	}
		
		
		System.out.println(Result);
		
		

	}

}
