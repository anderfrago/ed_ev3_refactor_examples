package org.cuatrovientos.ed;

public class Customer {
	String name;
	int id;
	int age;
	boolean isUnemployed;
	
	public Customer() {
		init();
	}
	public void init() {
		name = "Eugene Krabs";
		id = 42;
	}
	
	public int getAge() {
		return this.age;
	}
	public boolean isUnemployed() {
		return this.isUnemployed;
	}
	
	
	public String toString() {
		return id + ":" + name;
	}
}
