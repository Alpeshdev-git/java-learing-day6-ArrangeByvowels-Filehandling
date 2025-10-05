package uitlity;

import java.util.Set;
import java.util.TreeSet;

public class Demo {

	public static void main(String[] args) {
		Set<String> s=new TreeSet<>(new ComparebyVowel() );
		s.add("ALpesh");
		s.add("Allpesh");
		s.add("Aarshal");
		s.add("henry");
		s.add("raj");
		s.add("Chhaya");
		s.add("jar");		
		
		for(String s1:s)
		{
			System.out.println(s1);
		}

	}

}
