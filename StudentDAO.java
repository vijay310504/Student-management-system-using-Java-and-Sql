package Student_Management_System;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    // CREATE operation
    public void addStudent(Student student) throws SQLException {
        String sql = "INSERT INTO students (roll_number, name, grade) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, student.getRollNumber());
            stmt.setString(2, student.getName());
            stmt.setString(3, student.getGrade());
            stmt.executeUpdate();
        }
    }

    // READ operation
    public Student getStudent(int rollNumber) throws SQLException {
        String sql = "SELECT * FROM students WHERE roll_number = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, rollNumber);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Student(
                            rs.getInt("roll_number"),
                            rs.getString("name"),
                            rs.getString("grade")
                    );
                }
            }
        }
        return null;
    }

    // UPDATE operation
    public void updateStudent(Student student) throws SQLException {
        String sql = "UPDATE students SET name = ?, grade = ? WHERE roll_number = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, student.getName());
            stmt.setString(2, student.getGrade());
            stmt.setInt(3, student.getRollNumber());
            stmt.executeUpdate();
        }
    }

    // DELETE operation
    public void deleteStudent(int rollNumber) throws SQLException {
        String sql = "DELETE FROM students WHERE roll_number = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, rollNumber);
            stmt.executeUpdate();
        }
    }

    // READ all students operation
    public List<Student> getAllStudents() throws SQLException {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT roll_number, name, grade FROM students";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                students.add(new Student(
                        rs.getInt("roll_number"),
                        rs.getString("name"),
                        rs.getString("grade")
                ));
            }
        }
        return students;
    }
}