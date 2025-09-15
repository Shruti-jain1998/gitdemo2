package Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class Test5 {

	public static void main(String[] args) {
		String s[]= {"shruti","juhi","sara","sara"};
		List<String> list=Arrays.asList(s);
		List<String> add=new ArrayList<String>();
		for(String l:list) {
			if(l.contains(l)) {
				add.add(l);
			}
		}
		for(String s1:add) {
			System.out.println(s1);
		}
	}
}
