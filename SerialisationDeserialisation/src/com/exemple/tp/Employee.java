package com.exemple.tp;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Base64;


public class Employee implements Serializable {
	private static final long serialVersionUID = 1L;

	private final int id;
	private final String name; 
	private final double salary;
	private transient String password; 

	public Employee(int id, String name, double salary, String password) {
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.password = password;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public double getSalary() {
		return salary;
	}

	public String getPassword() {
		return password;
	}
	
	private void writeObject(ObjectOutputStream oos) throws IOException {
		oos.defaultWriteObject();
		
		String encrypted = (password == null) ? null : Base64.getEncoder().encodeToString(password.getBytes());
		oos.writeObject(encrypted);
	}
	
	private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException{
		ois.defaultReadObject();
		
		String encrypted = (String) ois.readObject();
		password = (encrypted == null) ? null : new String(Base64.getDecoder().decode(encrypted));
	}

	@Override
	public String toString() {
		return String.format("Employee[id=%d, name=%s, salary=%.2f, password=%s]", id, name, salary,
				(password == null ? "null" : password));
	}
}