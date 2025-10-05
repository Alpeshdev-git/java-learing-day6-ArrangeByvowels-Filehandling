package uitlity;

import java.util.Comparator;

public class ComparebyVowel implements Comparator<String> {
     
public ComparebyVowel() {
		
	}
         
	public int compare(String s1,String s2)
	{
		int diff=0;
			String lowerCaseStr = s1.toLowerCase();
            int count1=0;
	        for (int i = 0; i < lowerCaseStr.length(); i++) {
	            char ch = lowerCaseStr.charAt(i);
	            switch (ch) {
	                case 'a':
	                case 'e':
	                case 'i':
	                case 'o':
	                case 'u':
	                         count1++;
	                         break;
	            }
	        }
	        
	        String lowerCaseStr1 = s2.toLowerCase();
            int count2=0;
	        for (int i = 0; i < lowerCaseStr1.length(); i++) {
	            char ch = lowerCaseStr1.charAt(i);
	            switch (ch) {
	                case 'a':
	                case 'e':
	                case 'i':
	                case 'o':
	                case 'u':
	                         count2++;
	                         break;
	            }
	        }
	        
	        if(count1-count2>0)
	        {
	        	return -1;
	        }
	        else if(count1-count2<0)
	        {
	        	return +1;
	        }
	        else
	        {
	        	diff=s1.compareTo(s2);
	        }
		
		return diff;
	}
	    
}
