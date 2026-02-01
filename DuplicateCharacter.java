package main;

public class DuplicateCharacter {
	public static void main(String[] args) {
		String s= "banana";
		char[] ch=s.toCharArray();
		String temp=" ";
		
		for(int i=0; i<s.length();i++) {
			for(int j=i+1;j<s.length();j++) {
				
				if(ch[i]==ch[j]) {
					temp=temp+ch[i];
					
				}
			}
		}
		System.out.println("duplicate character : " +temp);
	}

}
