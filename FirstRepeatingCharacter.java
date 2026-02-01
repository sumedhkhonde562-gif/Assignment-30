package main;

public class FirstRepeatingCharacter {
	public static void main(String[] args) {
		String s= "banana";
		
		for(int i=0; i<s.length();i++) {
			boolean unique = true ;
			for(int j=0; j<s.length();j++) {
				if(i !=j && s.charAt(i)==s.charAt(j)) {
					unique = false;
				}
			}
			if(unique) {
				System.out.println("The First unique Character is "+s.charAt(i));
				break;
			}
		}
	}

}
