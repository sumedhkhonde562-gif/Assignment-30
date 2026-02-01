package main;

public class CountLetter {
	public static void main(String[] args) {
		String s = "Hello Java 2026";
		
		int upperCount = 0;
		int lowerCount = 0;
		
		for(int i=0; i<s.length();i++) {
			char ch = s.charAt(i);
			
			if(Character.isUpperCase(ch)) {
				upperCount++;
				
				
			} else if (Character.isLowerCase(ch)) {
				lowerCount++;
			}
		}
		
		System.out.println("Uppercase:" + upperCount);
		System.out.println("Lowercase: " + lowerCount);
		
	}

}
