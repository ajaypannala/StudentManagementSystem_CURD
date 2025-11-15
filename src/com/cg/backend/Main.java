package com.cg.backend;
import java.sql.SQLException;
import java.util.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stu
	        Scanner sc = new Scanner(System.in);
	        StudentDAO dao = new StudentDAO();

	        while (true) {
	            System.out.println("\n--- Student Management System ---");
	            System.out.println("1. Add Student");
	            System.out.println("2. View Students");
	            System.out.println("3. Update Student");
	            System.out.println("4. Delete Student");
	            System.out.println("5. Exit");
	            System.out.print("Enter choice: ");
	            int choice = sc.nextInt();

	                switch (choice) {
	                    case 1:
	                        System.out.print("Enter name: ");
	                        String name = sc.next();
	                        System.out.print("Enter age: ");
	                        int age = sc.nextInt();
	                        System.out.print("Enter city: ");
	                        String city = sc.next();
	                        dao.addStudent(name, age, city);
	                        break;
	                    case 2:
	                        dao.viewStudents();
	                        break;
	                    case 3:
	                        System.out.print("Enter ID to update: ");
	                        int id = sc.nextInt();
	                        System.out.print("Enter new city: ");
	                        String newCity = sc.next();
	                        dao.updateStudent(id, newCity);
	                        break;
	                    case 4:
	                    	System.out.println("Enter ID to Delete");
	                    	int id1=sc.nextInt();
	                    	dao.deleteStudent(id1);
	                    
	                    case 5:
	                        System.out.println("Exiting... ");
	                        sc.close();
	                        return;
	                    default:
	                        System.out.println("Invalid choice!");
	                }
	        }
	}
}
