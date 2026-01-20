package j18;

import java.util.HashSet;
import java.util.Set;

import com.sun.java.swing.plaf.windows.WindowsPasswordFieldUI;

public class CommonPrefix {
	public String longestCommonPrefix(String[] strs) {
	
		String result = strs[0];

        for (int i = 1; i < strs.length; i++) {
            while (!strs[i].startsWith(result)) {
            	result = result.substring(0, result.length() - 1);
                if (result.isEmpty()) return "";
            }
        }
     
		return result;
	}
	
	 public int removeDuplicates(int[] nums) {
		 int result=1;
	        for(int i =1; i<nums.length; i++) {
	        	if(nums[i]!=nums[i-1]) {
	        		nums[result]= nums[i];
	        		result++;
	        	}
	        	
	        }
	        return result;
	    } 
	 
	 public int removeElement(int[] nums, int val) {
		 int result=0;
		 for(int i=0; i<nums.length; i++) {
			 if(nums[i]!=val) {
				 nums[result]=nums[i];
				 result++;
			 }
			 
		 }
		 return result;
	    }
	 
	 public int strStr(String text, String brokenLetters) {
		 Set<Character> broken = new HashSet<>();
	        for (char c : brokenLetters.toCharArray()) {
	            broken.add(c);
	        }

	        int count = 0;
	        String[] words = text.split(" ");

	        for (String word : words) {
	            boolean canType = true;

	            for (char c : word.toCharArray()) {
	                if (broken.contains(c)) {
	                    canType = false;
	                    break;
	                }
	            }

	            if (canType) {
	                count++;
	            }
	        }

	        return count;
	    }
	 
	 public String longestPalindrome(String s) {
		 

	        
	        
	    }

	 
}

