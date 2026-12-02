package JavaPrograms;

public class Find_Duplicate_Charector {

	public static void main(String[] args) {
		
		String str = "Automations Seleniun";
		for(int i=0; i< str.length(); i++) {
			
			for(int j=i+1; j< str.length(); j++) {
				
				if(str.charAt(i)==str.charAt(j)) {
					
					if(str.indexOf(str.charAt(i))==i) {
						
						System.out.println("Duplicate:"+str.charAt(i));
					}
				       
				    break;
				
				}
				
				
			}
			
			
			
			
		}
		

	}

}
