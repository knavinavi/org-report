package com.company.report.model;

import java.util.ArrayList;
import java.util.List;

public class Employee {
	private final int id;
	private final String name;
	private final Integer managerId;
	private final double salary;
	private final List<Employee> subordinates = new ArrayList<>();

	public Employee(int id, String name, Integer managerId, double salary) {
		this.id = id;
		this.name = name;
		this.managerId = managerId;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public Integer getManagerId() {
		return managerId;
	}

	public double getSalary() {
		return salary;
	}

	public List<Employee> getSubordinates() {
		return subordinates;
	}

	public void addSubordinate(Employee e) {
		subordinates.add(e);
	}
}
