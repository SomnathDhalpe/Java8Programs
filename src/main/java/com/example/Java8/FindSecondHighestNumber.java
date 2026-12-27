package com.example.Java8;

import java.util.*;
import java.util.stream.Stream;

public class FindSecondHighestNumber {
	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(23,2,3,22,33,2,4,22);
		
		
		Stream<Integer> list1=list.stream().distinct().sorted(Comparator.reverseOrder()).skip(3);
		list1.forEach(System.out::println);
		
	}

}
