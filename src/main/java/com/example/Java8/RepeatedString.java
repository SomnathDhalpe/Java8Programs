package com.example.Java8;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class RepeatedString {
	public static void main(String[] args) {
		
		/*
		 * List<String> list=Arrays.asList("Str","str","chr","chr","str","STR"); String
		 * map=IntStream.range(0, list.size())
		 * .filter(n->n==0||!list.get(n).equalsIgnoreCase(list.get(n-1))) .mapToObj(n->
		 * { int j=n+1; while(j<list.size()&&list.get(n).equalsIgnoreCase(list.get(j)))
		 * { j++; } return (j-n)+""+list.get(n); }).collect(Collectors.joining());
		 * System.out.println(map);
		 */

/*	
List<String> list2=IntStream.range(1,100).mapToObj(n->n%15==0?"PingPong":n%5==0?"Ping":n%3==0?"Pong":String.valueOf(n)).collect(Collectors.toList());
List<String> list3=list2.stream().map(n->n.equalsIgnoreCase("PingPong")?"John":n.equalsIgnoreCase("Ping, Pong,")?"charter":n).collect(Collectors.toList());
	System.out.print(list3);*/
	
List<Integer> num= Arrays.asList(1,3,5,7,9);
/*
 * List<List<Integer>> sumnum=IntStream.range(0,
 * num.size()-2).filter(n->num.get(n)+num.get(n+1)==num.get(n+2))
 * .mapToObj(n->Arrays.asList(num.get(n),num.get(n+1),num.get(n+2))).collect(
 * Collectors.toList()); System.out.println(sumnum);
 */
int target=6;

sumOftwo(num, target);
	}
public static void sumOftwo(List<Integer> num, Integer target)
{
	Map<Integer, Integer> map2=new HashMap<>();
	
	if(num.equals(null)||target.equals(null))
	{
		throw new NullPointerException("Please enter the number");
	}
	for(int i=0;i<num.size();i++)
	{
		int complement=target-num.get(i);
		if(map2.containsKey(complement))
		{
			System.out.println(complement+", "+num.get(i));
		}
		
		map2.put(num.get(i), i);
	}
	
	System.out.println("||||||||||||||||||||||||||||UniqueLIst|||||||||||||||||||||||||");
	List<Integer> numbers=Arrays.asList(23,23,33,33,4);
	Set<Integer> set=new LinkedHashSet<>();
	StringBuffer sb=new StringBuffer();
	for(Integer nums:numbers)
	{
		if(set.contains(nums))
		{
		sb= sb.append(nums).append(" ");	
		
		}	
			set.add(nums);
	}
	System.out.println("Duplicate numbers");
	System.out.println(sb);
	System.out.println("duplicate removed");
	System.out.println(set);
	
	}

	
}