package com.studentmanagement.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.studentmanagement.db.DBConnection;
import com.studentmanagement.model.Student;

/**
 * DAO = "Data Access Object".
 * This class is the ONLY place in the project that writes SQL for the `student` table.
 * Main.java never talks to the database directly - it always calls a method here.
 *
 * Every method:
 *   1. Opens a connection (DBConnection.getConnection())
 *   2. Prepares an SQL statement with placeholders (?)
 *   3. Fills in the placeholders (this is what PreparedStatement is for -
 *      it is safer than gluing text together, and it handles quotes/escaping for you)
 *   4. Runs the statement
 *   5. Closes everything in a try-with-resources block (auto-closes connection/statement)
 */
public class StudentDAO {

    // ---------- CREATE ----------
    public boolean addStudent(Student student) {
        String sql = "INSERT INTO student (name, phone, email, course, joining_date) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, student.getName());
            pst.setString(2, student.getPhone());
            pst.setString(3, student.getEmail());
            pst.setString(4, student.getCourse());
            pst.setDate(5, student.getJoiningDate());

            int rowsInserted = pst.executeUpdate(); // returns how many rows were affected
            return rowsInserted > 0;

        } catch (SQLException e) {
            System.out.println("ERROR while adding student: " + e.getMessage());
            return false;
        }
    }

    // ---------- READ (all students) ----------
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM student ORDER BY student_id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                students.add(mapRowToStudent(rs));
            }

        } catch (SQLException e) {
            System.out.println("ERROR while fetching students: " + e.getMessage());
        }
        return students;
    }

    // ---------- READ (one student by id) ----------
    public Student getStudentById(int studentId) {
        String sql = "SELECT * FROM student WHERE student_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, studentId);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return mapRowToStudent(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("ERROR while searching student: " + e.getMessage());
        }
        return null; // no student found with that id
    }

    // ---------- UPDATE ----------
    public boolean updateStudent(Student student) {
        String sql = "UPDATE student SET name = ?, phone = ?, email = ?, course = ?, joining_date = ? "
                   + "WHERE student_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, student.getName());
            pst.setString(2, student.getPhone());
            pst.setString(3, student.getEmail());
            pst.setString(4, student.getCourse());
            pst.setDate(5, student.getJoiningDate());
            pst.setInt(6, student.getStudentId());

            int rowsUpdated = pst.executeUpdate();
            return rowsUpdated > 0;

        } catch (SQLException e) {
            System.out.println("ERROR while updating student: " + e.getMessage());
            return false;
        }
    }

    // ---------- DELETE ----------
    public boolean deleteStudent(int studentId) {
        String sql = "DELETE FROM student WHERE student_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, studentId);

            int rowsDeleted = pst.executeUpdate();
            return rowsDeleted > 0;

        } catch (SQLException e) {
            System.out.println("ERROR while deleting student: " + e.getMessage());
            return false;
        }
    }

    // ---------- Helper: converts one ResultSet row into a Student object ----------
    private Student mapRowToStudent(ResultSet rs) throws SQLException {
        Student student = new Student();
        student.setStudentId(rs.getInt("student_id"));
        student.setName(rs.getString("name"));
        student.setPhone(rs.getString("phone"));
        student.setEmail(rs.getString("email"));
        student.setCourse(rs.getString("course"));
        student.setJoiningDate(rs.getDate("joining_date"));
        return student;
    }
}
