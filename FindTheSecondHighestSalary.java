package com.kodewala.streamapi.lazyintroduction.day5;
import java.util.*;

import java.util.Arrays;

public class FindTheSecondHighestSalary {
	
	/**
	 * This is the class that will be print the highest salary. 
	 * There will be the logic that is making the stream  and then  it map to salary  and then it remove the uniquness and then it sort by  comparing the 
	 * values of long and then it linit 2 and skip 1  and print the result.   this can be seen below here in the class.
	 * @param args
	 */
	
	public static void main(String[] args) {
		
	Employee e1=new Employee("Pankaj",2000,"Mp","It");
	Employee e2=new Employee("Ravi",3000,"Mp","IT");
	Employee e3=new Employee("Rakesh",4000,"Mp","IT");
	Employee e4=new Employee("Ramesh",5000,"Mp","IT");
	Employee e5=new Employee("Rohit",6000,"Mp","IT");
	Employee e6=new Employee("Raghav",7000,"Mp","IT");
	List<Employee> emp=Arrays.asList(e1,e2,e3,e4,e5,e6);
	 emp.stream()
	 .map(m->m.getSalary())
	 .distinct().
	 sorted((m1,m2)-> Long.compare(m2, m1))
	 .limit(2).skip(1).forEach(s->System.out.println(s));
	
	
	
	}
}
