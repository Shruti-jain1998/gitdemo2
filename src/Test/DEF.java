package Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class DEF {

	public static void main(String[] args) {
		
		
		Comparator<String> conn=new Comparator<String>() {
			
			@Override
			public int compare(String o1, String o2) {
				if(o1.length()>o2.length())
				return 1;
				else
					return -1;
			}
		};
		
		List<String> names=new ArrayList<String>();
		names.add("shruti");
		names.add("juhi");
		names.add("tinisfff");
		Collections.sort(names,conn);
        System.out.println(names);
	}

}
