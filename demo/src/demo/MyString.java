package demo;

public class MyString {
	
	
	public static void main(String[] args) {
		System.out.println(reverse("hello world"));
	}
		
	public static String multi(String s) {
			String updated ="";
		for(int i=0;i<s.length();i++) {
			
			if(i==0||s.charAt(i-1)==' ') {
				String s2 = s.charAt(i)+"";
				s2 =s2.toUpperCase();
				updated+=s2;
			}else {
				updated+=s.charAt(i);
			}
			
		}
		
		return updated;
	}
	
	
	public static String reverse(String s) {
		String reverseString="";
		
		int first=0;
		int last=0;
		char[] ch =s.toCharArray();
		for(int i=0;i<ch.length; i++) {
			if(ch[i]==' '||i==ch.length-1) {
				for(int j =i==ch.length-1?i:i-1;j>=first;j--) {
					reverseString+=ch[j]+ "";
					
				}
				if(i!=ch.length-1) {
					reverseString+=" ";
				}
				first=i+1;
			}
			
		}
		
		return reverseString;
	}
	
	public static String subPalidrom(String s) {
		String palidrome=" ";
		
		return palidrome;
		
		
	}
}
