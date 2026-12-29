package com.kodewala.streamapi.lazyintroduction.day5;
import java.util.*;
import java.util.stream.Collectors;

public class Driver {
	/**
	 * @author prince
	 * This class will Find the first string starting with 'R'.
	 * @param args
	 */
	public static void main(String[] args) {
		
		
		
		    List<String> list = new ArrayList<String>();
		    
		    list.add("Java");
		    list.add("Spring Boot");
		    list.add("Hibernate");
		    list.add("SQL");
		    list.add("RDBMS");
		    list.add("Microservices");

		    //System.out.println("The lsit that was passed ="+list);
		    
		//List<String> result=list.stream().filter(e->e.startsWith("R")).limit(1).toList();
		
		    Optional<String> result=list.stream().map(e->e.toLowerCase()).filter(e->e.startsWith("r")).findFirst();
		
	System.out.println(result.get());
		
//	 Check whether any string starts with 'M'
//	 Find the first non-repeating character from a given String  ? word="swiss"
//
//	IMPORTANT – SIR EMPHASIZED THIS AS AN INTERVIEW QUESTION
	
// 4. Find the highest salary from a List of Employee objects
// 5. Find the second-highest salary from a List of Employee objects
//		
	}
	
}
