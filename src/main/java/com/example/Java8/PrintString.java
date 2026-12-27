package com.example.Java8;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class PrintString {
	public static void main(String[] args) {
		
		 IntStream.range(1,100).forEach(n->System.out.println(n%15==
		 0?"java programming":n%3==0?"java" :n%5==0?"Programming":String.valueOf(n)));
		 
 System.out.println("//////////////////////sumOfThirdNumber//////////////////////////////");
		List<Integer> list=Arrays.asList(3, 5, 12, 17, 22);
		List<Integer> result=IntStream.range(0, list.size()-2)
				.filter(i->(long)list.get(i)+list.get(i+1)==list.get(i+2))
				.mapToObj(i->Arrays.asList(list.get(i),
						list.get(i+1),
						list.get(i+2))).findFirst().orElse(Collections.emptyList());
		System.out.println(result);
		
		
		
		
		
		
	
System.out.println("////////////////RepeatedCharacters/////////");

String s="aabbccda";
String a=IntStream.range(0, s.length()-1)
.filter(i->i==0
|| s.charAt(i)!=s.charAt(i-1))
.mapToObj(i->{
	int j=i+1;
	
	while(j<s.length()&&s.charAt(i)==s.charAt(j))
	{
		j++;
	}
	return (j-i)+""+s.charAt(j);
})
.collect(Collectors.joining());
System.out.println(a);


System.out.println("///////////////////////////Java?????????????");

String c="aabbccda";
int count=1;
StringBuilder sb=new StringBuilder();
for(int i=0;i<c.length();i++)
{

	if(i+1<c.length()&&c.charAt(i)==c.charAt(i+1))
	{
		count++;
	}
	else
	{
		sb.append(count).append(c.charAt(i));
		count=1;
	}
		
}
System.out.println(sb);

	}
}
