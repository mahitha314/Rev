package com.example.demo;

public class Employee {
	private String name;
	private int salary;
	private int bonus;
	private int totalSalary;
	private String grade;

	// setters (required for XML)
	public void setName(String name) {
		this.name = name;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public void setBonus(int bonus) {
		this.bonus = bonus;
	}

	public void setTotalSalary(int totalSalary) {
		this.totalSalary = totalSalary;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}
	public String getDetails() {
		return "Name: " + name + ", Salary: " + salary + ", Bonus: " + bonus + ", Total Salary: " + totalSalary
				+ ", Grade: " + grade;
	}


}
