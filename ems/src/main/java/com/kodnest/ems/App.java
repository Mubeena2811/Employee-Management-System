package com.kodnest.ems;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
	
	static SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
	static Scanner scan = new Scanner(System.in);
    public static void main(String[] args) {
    	
    	System.out.println("WELCOME TO EMPLOYEE MANAGEMENT SYSTEM");
    	while(true) {
    	System.out.println("Press 1 -> AddEmployee");
    	System.out.println("Press 2 -> GetEmployee");
    	System.out.println("Press 3 -> DeleteEmployee");
    	System.out.println("Press 4 -> UpdateEmployee");
    	System.out.println("Press other -> Exit");
    	int ch = scan.nextInt();
    	
    	switch (ch) {
    	case 1: addEmployee();
    	break;
    	case 2:getEmployee();
    	break;
    	case 3: deleteEmployee();
    	break;
    	case 4: updateEmployee();
    	break;
    	default:System.out.println("Thank You");
    	factory.close();
    	scan.close();
    	return;
    	}
    	}
       }
    public static void addEmployee() {
    	Session session = factory.openSession();
    	Transaction transaction = session.beginTransaction();
    	System.out.println("Enter employee name,salary,email");
    	Employee employee = new Employee(scan.next(), scan.nextInt(), scan.next());
    	session.persist(employee);
    	transaction.commit();
    	session.close();
    	 }
    
    public static void getEmployee() {
    	Session session = factory.openSession();
    	Transaction transaction = session.beginTransaction();
    	System.out.println("Enter Employee Id");
    	int id = scan.nextInt();
    	Employee obj = session.get(Employee.class, id);
    	if(obj!=null) {
    		System.out.println(obj);
    	} else {
    		System.out.println("Employee with id:" +id+ "Does not Exist Please try again");
    		}
    	transaction.commit();
    	session.close();
    	}
    
    public static void deleteEmployee() {
    	Session session = factory.openSession();
    	Transaction transaction = session.beginTransaction();
    	System.out.println("Enter Employee Id");
    	int id = scan.nextInt();
    	Employee obj = session.get(Employee.class, id);
    	if(obj!=null) {
    		session.remove(obj);
    		System.out.println("Employee with id:" +id+ "Deleted Successfully");
    		}
    	else {
    		System.out.println("Employee with id:" +id+ "Does not Exist please try again");
    	}
    	transaction.commit();
    	session.close();
    	}
    
    public static void updateEmployee() {
    	Session session = factory.openSession();
    	Transaction transaction = session.beginTransaction();
    	System.out.println("Enter Employee Id");
    	int id = scan.nextInt();
    	Employee obj = session.get(Employee.class, id);
    	if(obj!=null) {
    		System.out.println("Enter new name,salary and email");
    		obj.setName(scan.next());
    		obj.setSalary(scan.nextInt());
    		obj.setEmail(scan.next());
    		
    		session.persist(obj);
    		System.out.println("Employee updated Successfully");
    		
    	} else {
    		System.out.println("Employee with id: "+ id+ "Doesnot Exist please try again");
    	}
    	transaction.commit();
		session.close();
}
}
