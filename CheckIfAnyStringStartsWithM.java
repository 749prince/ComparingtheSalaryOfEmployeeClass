package com.kodewala.streamapi.lazyintroduction.day5;
import java.util.*;
public class CheckIfAnyStringStartsWithM {

	/**
	 * @author prince
	 * This class will give the first word that is starting with M and also it will prnt it.\
	 * The list  of string will be first converted into streams and then it will use the filter to  filter out the obj strats with M.
	 * After this if any object  finds it will print.
	 * @param args
	 */
	
	public static void main(String[] args) {
		
		List<String> str=Arrays.asList("Mall","Sell","Kapil","Mango","Mumbai");
		
		//this  will use the anymatch and return type of anymatch is boolean soo that it will give the result in true or flase. 
		
		boolean result=str.stream().map(e->e.toLowerCase()).anyMatch(e->e.startsWith("m"));
		System.out.println(result);
	}
	
}
