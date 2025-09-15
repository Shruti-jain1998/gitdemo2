package Test;

import java.util.Arrays;
import java.util.List;

public class Runnable1 {

	public static void main(String[] args) {
		
		List<String> names=Arrays.asList("Ram","Shayam","Mohan");
		
		names.stream().filter(s->s.startsWith("R")).forEach(s->System.out.println(s));
		
		
		for(String s:names) {
			if(s.startsWith("R")) {
				System.out.println(s);
			}
		}
		
	}

}
