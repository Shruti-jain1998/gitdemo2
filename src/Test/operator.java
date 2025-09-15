package Test;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Vector;

public class operator {

	public static void main(String[] args) {

		TreeMap<Integer, String> tm = new TreeMap<>();
		tm.put(101, "Rahul");
		tm.put(109, "Amit");
		tm.put(103, "Vijay");
		tm.put(102, "Suresh");
		tm.put(108, "Prashant");

		System.out.println("Size: " + tm.size());
		System.out.println("Contains key 103? " + tm.containsKey(103));
		System.out.println("First key: " + tm.firstKey());
		System.out.println("Last key: " + tm.lastKey());
		System.out.println("Value for 108: " + tm.get(108));
		System.out.println("Key set: " + tm.keySet());
		System.out.println("Entry set: " + tm.entrySet());
		tm.clear();
		System.out.println("After clear: " + tm);


	}

}
