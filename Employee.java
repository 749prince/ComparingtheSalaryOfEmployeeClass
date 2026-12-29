package com.kodewala.streamapi.lazyintroduction.day5;

public class Employee {

	String name;
	int salary;
	String address;
	String department;
	public Employee(String name, int salary, String address, String department) {
		super();
		this.name = name;
		this.salary = salary;
		this.address = address;
		this.department = department;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	
}
