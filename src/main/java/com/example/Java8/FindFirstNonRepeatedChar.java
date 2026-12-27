package com.example.Java8;

import java.util.*;
import java.util.stream.*;


public class FindFirstNonRepeatedChar {

	public static void main(String[] args) {
		String str = "swiss";
		Map<Character, Integer> map=new LinkedHashMap<>();
		for(char ch:str.toCharArray())
		{
			map.put(ch,map.getOrDefault(ch,0)+1);
		}
		System.out.println(map);
		for(Map.Entry<Character, Integer> entry:map.entrySet())
		{
			if(entry.getValue()==1)
			{
				System.out.println(entry.getKey());
				break;
			}
		}
		Character unique=str.chars().mapToObj(ch->(char) ch).collect(Collectors.groupingBy(e->e,LinkedHashMap::new,Collectors.counting()))
		.entrySet().stream().filter(e->e.getValue()==1).map(e->e.getKey()).findFirst().orElse(null);
		System.out.println(unique);
		
	}
}
