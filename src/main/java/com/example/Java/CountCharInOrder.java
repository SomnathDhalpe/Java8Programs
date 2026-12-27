package com.example.Java;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
public class CountCharInOrder {
	public static void main(String[] args) {
		
	
	
	String s="aabbccac";

	int count=1;
	StringBuffer sb=new StringBuffer();
	for(int i=0;i<s.length();i++)
		{
		if(i+1<s.length()&&s.charAt(i)==s.charAt(i+1))
		{
			count++;
		}
		else
		{
		sb.append(count).append(s.charAt(i));
		count=1;
		}
	

		}
	System.out.println(sb);
	
	List<Integer> list=Arrays.asList(1,3,5,7,8);
	int target= 6;
	List<Integer> map=IntStream.range(0, list.size())
			.filter(n->list.get(n)+list.get(n+1)==target)
			.mapToObj(n->list.get(n),list.get(n+1)).collect(Collectors.toList());
			System.out.println(map);
}
}