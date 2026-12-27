package com.example.Java8;

import java.util.HashMap;
import java.util.Map;

public class ComplementNumber {
	public static Map<Integer, Integer> sum(int[]a,int target)
	{
		Map<Integer, Integer> map=new HashMap<>();
		for(int i=0;i<a.length; i++)
		{
			int complement=target-a[i];
			if(map.containsKey(complement))
			{
				System.out.println(map.get(complement)+ " "+i);
				
				
				}
		
		map.put(a[i], i );
		}
		return map;
	}
	
	public static void main(String[] args) {
		int a[]= {1,3,5,7,9};
		int target=6;
	sum(a,target);
	}

}
