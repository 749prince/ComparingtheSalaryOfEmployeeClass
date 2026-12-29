package com.kodewala.streamapi.lazyintroduction.day5;
import java.util.*;
import java.util.List.*;
import java.util.Arrays.*;


/**
 * @author prince
 * 
 * This is the class that will find the hghest salary from the employee object.
 * The class will use the findanyh, find first.
 */

class FindTheHighestSalaryFromEmployeeObj {
	
	public static void main(String[] args) {
		
		
		Employee emp=new Employee("Rohit", 45000 , "MP" , "IT");
		Employee emp1=new Employee("Sumit", 49000 , "MP" , "IT");
		Employee emp2=new Employee("Rakesh", 48000 , "MP", "IT");
		Employee emp3=new Employee("Sambhu", 46000 , "MP", "IT");
		Employee emp4=new Employee("Ronit", 44000 , "MP" , "IT");
		
	       List<Employee> sal=Arrays.asList(emp,emp1,emp2,emp3,emp4);
	       
	       sal.stream().sorted((e,m)->m.getSalary()-e.getSalary()).distinct().limit(2).skip(1).forEach(e->System.out.println(e.getSalary()));
	       
	       
	       
	       
	}
	
	
       
       
}
