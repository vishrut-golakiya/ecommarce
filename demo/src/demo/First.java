package demo;

import java.util.Arrays;
import java.util.Scanner;

public class First {

	public static void main(String[] args) {
		
		System.out.println(reverse(1230));
	
	
	}
	

	
	public static int myAtoi(String s) {
	    char[] a = s.toCharArray();
	    int i = 0;
	    int n = a.length;

	    int num = 0;    
	    int sign = 1;


	    while (i < n && a[i] == ' ') {
	        i++;
	    }

	 
	    if (i < n && (a[i] == '+' || a[i] == '-')) {
	        sign = (a[i] == '-') ? -1 : 1;
	        i++;
	    }

	    while (i < n && a[i] >= '0' && a[i] <= '9') {
	        num = num * 10 + (a[i] - '0');

	        i++;
	    }

	    return (int)(sign * num);
	}
	
	
	public static String longestSubString(String s) {
		
		String subString = "";
		char[] a = s.toCharArray();
		
		for(int i=0; i<a.length; i++) {
			
			
		}
		
		
		
		return subString;
		
	}
	
	
	public static String longestPalindrome(String s) {
		String subString = "";
		char[] a = s.toCharArray();
		
		for(int i =0; i<a.length; i++) {
			String p = "";
			for(int j=i+1; j<a.length; j++) {
				
				
			}
			
		}
		
		
		return subString;
	}
	
	
	public static String zingZang(String s, int numofrows) {
		
		
		
		
		return null;
	}
	public static int reverse(int n) {
		
		 int temp = n<0?n*-1:n;
		    int reverse = 0;

		    while (temp > 0) {
		        int digit = temp % 10;       
		        reverse = reverse * 10 + digit; 
		        temp = temp / 10;            
		    }
		   
		    return n<0?-reverse:reverse;
	}
	
	

}





