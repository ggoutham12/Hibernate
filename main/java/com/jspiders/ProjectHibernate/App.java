package com.jspiders.ProjectHibernate;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class App {
	public static void main(String[] args) {
		System.out.println("Hello..World!...");
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
	}
}
