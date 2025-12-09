package com.exemple.tp;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
	public static void main(String[] args) {
		final String filePath = "employees.ser";
		final String filePath2 = "employeesMap.ser";

		List<Employee> staff = new ArrayList<>();
		staff.add(new Employee(1, "Hassan", 3000.0, "pwdHassan"));
		staff.add(new Employee(2, "Taha", 3500.5, "pwdTaha"));
		staff.add(new Employee(3, "Oussama", 2800.75, "pwdOussam"));

		Map<Integer, Employee> staff2 = new HashMap<>();
		staff2.put(1, new Employee(1, "Hassan", 3000.0, "pwdHassan"));
		staff2.put(2, new Employee(2, "Taha", 3500.5, "pwdTaha"));
		staff2.put(3, new Employee(3, "Oussama", 2800.75, "pwdOussam"));

		try {
			SerializationUtil.serializeEmployees(filePath, staff);
			System.out.println("→ Sérialisation réussie dans " + filePath);
		} catch (IOException e) {
			System.err.println("Erreur de sérialisation : " + e.getMessage());
			return;
		}

		List<Employee> loaded;
		try {
			loaded = SerializationUtil.deserializeEmployees(filePath);
			System.out.println("→ Désérialisation réussie, objets restaurés :");
		} catch (IOException | ClassNotFoundException e) {
			System.err.println("Erreur de désérialisation : " + e.getMessage());
			return;
		}

		for (Employee emp : loaded) {
			System.out.println("  " + emp);
		}
		
		// ----------------------Map-------------------------
		
		try {
			SerializationUtil.serializeEmployeesMap(filePath2, staff2);
			System.out.println("→ Sérialisation réussie dans " + filePath2);
		} catch (IOException e) {
			System.err.println("Erreur de sérialisation : " + e.getMessage());
			return;
		}

		Map<Integer, Employee> loaded2;
		try {
			loaded2 = SerializationUtil.deserializeEmployeesMap(filePath2);
			System.out.println("→ Désérialisation réussie, objets restaurés :");
		} catch (IOException | ClassNotFoundException e) {
			System.err.println("Erreur de désérialisation : " + e.getMessage());
			return;
		}

		for (Map.Entry<Integer, Employee> entry : loaded2.entrySet()) {
			Integer id = entry.getKey();
			Employee emp = entry.getValue();
			System.out.println(id + " -> " + emp);
		}

		System.out.println("J'ai utilise la methode de base64 pour encrypter le password");
	}
}