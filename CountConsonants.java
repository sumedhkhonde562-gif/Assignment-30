package main;

public class CountConsonants {
	public static void main(String[] args) {
		String s= "Computer";
		int vcount= 0;
		int ccount=0;
		 
		s= s.toUpperCase();
		for(int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
				vcount++;
				
				
			}
			else if((ch >= 'A'&& ch<='Z')) {
				ccount++;
				
			}
		}
		System.out.println("Number of vowels: "+vcount);
		System.out.println("Number of Consonants: " + ccount);
		
		
	}

}
