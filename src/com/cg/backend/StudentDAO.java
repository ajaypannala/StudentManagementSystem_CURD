package com.cg.backend;
import java.sql.*;

public class StudentDAO {
	// CREATE
    public void addStudent(String name, int age, String city) throws SQLException {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("INSERT INTO student_curd(name, age, city) VALUES (?, ?, ?)");
        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setString(3, city);
        ps.executeUpdate();
        System.out.println("Student added successfully!");
        con.close();
    }

    // READ
    public void viewStudents() throws SQLException {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM student_curd");
        System.out.println("\n--- Student List ---");
        while (rs.next()) {
            System.out.println(rs.getInt("id") + " | " + rs.getString("name") +
                               " | " + rs.getInt("age") + " | " + rs.getString("city"));
        }
        con.close();
    }

    // UPDATE
    public void updateStudent(int id, String city) throws SQLException {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("UPDATE student_curd SET city=? WHERE id=?");
        ps.setString(1, city);
        ps.setInt(2, id);
        int rows = ps.executeUpdate();
        if (rows > 0)
            System.out.println("Student updated successfully!");
        else
            System.out.println("No student found with ID " + id);
        con.close();
    }
    // DELETE
 // DELETE
    public void deleteStudent(int id) throws SQLException {

        Connection con = DBConnection.getConnection();
        String sql = "DELETE FROM student_curd WHERE id = ?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows => 0) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("No student found with ID " + id);
        }

        con.close();
    }
    
}


