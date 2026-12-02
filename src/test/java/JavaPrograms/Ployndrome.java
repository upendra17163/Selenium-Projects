package JavaPrograms;

public class Ployndrome {

public static void main(String[]args) {
	
	
	/*LEVEL,RADAR,CIVIC,REFER,MOM,DAD,EYE, NUN, POP,WOW,ROTOR */
	

	String str = "EYET";
    String rev = "";
    
    for(int i = str.length()-1; i>=0; i--) {
    	 rev= rev+str.charAt(i);
    	
    }
	
	
	if (str.equals(rev)) {
		
		System.out.println("Reversed String is Polyindrom");
		
	}
	else {
	
	System.out.println("Not a Polyndrome ");
	
	}
	
} 
}