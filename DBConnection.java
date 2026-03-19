package com.jdbc;

import java.sql.*;

import java.sql.*;
import java.util.Scanner;

public class DBConnection {
    public static void main(String[] args) throws Exception {

        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_management", "root", "111");

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add  2.View  3.Update  4.Delete  5.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO students(name,age,course,marks) VALUES(?,?,?,?)");

                sc.nextLine();
                System.out.print("Name: ");
                ps.setString(1, sc.nextLine());

                System.out.print("Age: ");
                ps.setInt(2, sc.nextInt());

                sc.nextLine();
                System.out.print("Course: ");
                ps.setString(3, sc.nextLine());

                System.out.print("Marks: ");
                ps.setDouble(4, sc.nextDouble());

                ps.executeUpdate();
                System.out.println("Added!");

            } else if (ch == 2) {
                ResultSet rs = con.createStatement().executeQuery("SELECT * FROM students");

                while (rs.next()) {
                    System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " +
                            rs.getInt(3) + " " + rs.getString(4) + " " + rs.getDouble(5));
                }

            } else if (ch == 3) {
                PreparedStatement ps = con.prepareStatement(
                        "UPDATE students SET marks=? WHERE id=?");

                System.out.print("ID: ");
                ps.setInt(2, sc.nextInt());

                System.out.print("New Marks: ");
                ps.setDouble(1, sc.nextDouble());

                ps.executeUpdate();
                System.out.println("Updated!");

            } else if (ch == 4) {
                PreparedStatement ps = con.prepareStatement(
                        "DELETE FROM students WHERE id=?");

                System.out.print("ID: ");
                ps.setInt(1, sc.nextInt());

                ps.executeUpdate();
                System.out.println("Deleted!");

            } else if (ch == 5) {
                con.close();
                System.out.println("Exit...");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }
    }
}
