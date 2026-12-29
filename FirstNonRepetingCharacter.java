package com.kodewala.streamapi.lazyintroduction.day5;
import java.util.*;
public class FirstNonRepetingCharacter {

	/**
	 * @author prince
	 * This   class  will find the first non repeting character in the string.
	 * @param args
	 */
	
	public static void main(String[] args) {
//		String str="kkjsvnsnvksnklnkds";
//		List<String> str1=new ArrayList<String>();
//		
//		List<Character> result=str.chars().mapToObj(e->(char) e).toList();
//		Optional<Character> result1=result.stream().distinct().findFirst();
//		System.out.println(result1);
		
		String str="thisistheexamplestring";
		//here new key word is indexof nd the lastindexof is the main thing that is introduced.
		Optional<Character> result=str.chars().mapToObj(e->(char) e).filter(e->str.indexOf(e)==str.lastIndexOf(e)).findFirst();
		System.out.println(result.get());
		//this is  the logic that is made to get the first non repeting character
		/**
		 * in this logic the first thing is that it converting the 
		 * string into stream of characters and then it converts the strean of integers
		 * into object of that specific characters  and then it filters the
		 * characters according to there index  if the first indexis equal
		 * to the last index of the charater then it will catch the specific
		 * character and then after that it will use  findfirst it give that 
		 * specific character  as a output.
		 * 
		 * 
		 */	
	}
}
