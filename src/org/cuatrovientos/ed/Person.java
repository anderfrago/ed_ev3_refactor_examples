package org.cuatrovientos.ed;

public class Person {
	private String name;
	private Date birth;
	private Sex sex;

	public Person(String name, Date birth, int sexCode) {
		this.name = name;
		this.birth = birth;
		this.sex = new Sex(sexCode);
	} // getters/ setters…
}

