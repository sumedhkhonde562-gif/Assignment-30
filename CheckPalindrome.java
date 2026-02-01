package main;

public class CheckPalindrome {
	public static void main(String[] args) {
		System.out.println(checkPaliIgnoringCase("madam"));
	}
	
		public static boolean checkPaliIgnoringCase(String str) {
			
			int left = 0;
			int right =str.length()-1;
			
			str =str.toLowerCase();
			
			while(left<right) {
				if(str.charAt(left) !=str.charAt(right)) {
					return false;
				}
				left++;
				right--;
				
			}
			
			
			return true;
		}

}
