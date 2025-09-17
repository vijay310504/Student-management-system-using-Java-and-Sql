package Student_Management_System;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class StudentManagementSystem extends JFrame {
    private StudentDAO studentDAO;
    private JTable studentTable;
    private DefaultTableModel tableModel;

    private JTextField rollNumberField;
    private JTextField nameField;
    private JTextField gradeField;

    public StudentManagementSystem() {
        this.studentDAO = new StudentDAO();

        setTitle("Student Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // GUI Components
        JPanel panel = new JPanel(new BorderLayout());

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(4, 2));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputPanel.add(new JLabel("Roll Number:"));
        rollNumberField = new JTextField();
        inputPanel.add(rollNumberField);

        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Grade:"));
        gradeField = new JTextField();
        inputPanel.add(gradeField);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Student");
        JButton updateButton = new JButton("Update Student");
        JButton deleteButton = new JButton("Delete Student");
        JButton refreshButton = new JButton("Refresh");
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        // Table for displaying students
        tableModel = new DefaultTableModel(new String[]{"Roll Number", "Name", "Grade"}, 0);
        studentTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(studentTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        add(panel);

        // Action Listeners
        addButton.addActionListener(e -> addStudent());
        updateButton.addActionListener(e -> updateStudent());
        deleteButton.addActionListener(e -> deleteStudent());
        refreshButton.addActionListener(e -> loadStudents());

        // Initial load of data
        loadStudents();
    }

    private void addStudent() {
        try {
            int rollNumber = Integer.parseInt(rollNumberField.getText());
            String name = nameField.getText();
            String grade = gradeField.getText();
            Student newStudent = new Student(rollNumber, name, grade);
            studentDAO.addStudent(newStudent);
            JOptionPane.showMessageDialog(this, "Student added successfully!");
            loadStudents();
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid input: Roll Number must be a number.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error adding student: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateStudent() {
        try {
            int rollNumber = Integer.parseInt(rollNumberField.getText());
            String name = nameField.getText();
            String grade = gradeField.getText();
            Student updatedStudent = new Student(rollNumber, name, grade);
            studentDAO.updateStudent(updatedStudent);
            JOptionPane.showMessageDialog(this, "Student updated successfully!");
            loadStudents();
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid input: Roll Number must be a number.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error updating student: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteStudent() {
        try {
            int rollNumber = Integer.parseInt(rollNumberField.getText());
            studentDAO.deleteStudent(rollNumber);
            JOptionPane.showMessageDialog(this, "Student deleted successfully!");
            loadStudents();
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid input: Roll Number must be a number.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error deleting student: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadStudents() {
        try {
            tableModel.setRowCount(0); // Clear the table
            List<Student> students = studentDAO.getAllStudents();
            for (Student student : students) {
                tableModel.addRow(new Object[]{student.getRollNumber(), student.getName(), student.getGrade()});
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading students: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        rollNumberField.setText("");
        nameField.setText("");
        gradeField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentManagementSystem().setVisible(true));
    }
}