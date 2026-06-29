package org.core.curso.abstracts;

public class Scholar extends Employee {
	
	private int numHours;

	public Scholar(String name, int age, double salary, int numHours) {
		super(name, age, salary);
		this.numHours = numHours;
	}

	public int getNumHours() {
		return numHours;
	}

	public void setNumHours(int numHours) {
		this.numHours = numHours;
	}
	
	
}
