package com.exemple.tp;

import java.io.*;
import java.util.List;
import java.util.Map;

public class SerializationUtil {

	public static void serializeEmployees(String path, List<Employee> data) throws IOException {
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
			oos.writeObject(data);
		}
	}

	@SuppressWarnings("unchecked")
	public static List<Employee> deserializeEmployees(String path) throws IOException, ClassNotFoundException {
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
			return (List<Employee>) ois.readObject();
		}
	}
	
	public static void serializeEmployeesMap(String path, Map<Integer, Employee> data) throws IOException {
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
			oos.writeObject(data);
		}
	}

	@SuppressWarnings("unchecked")
	public static Map<Integer, Employee> deserializeEmployeesMap(String path) throws IOException, ClassNotFoundException {
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
			return (Map<Integer, Employee>) ois.readObject();
		}
	}
}