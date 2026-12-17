package com.studentmanagement.model;

import java.sql.Date;

/**
 * This is a plain "model" class. It represents ONE row of the `student` table
 * as a Java object. It has no database code in it at all - it just holds data
 * using private fields, and gives access to that data through getters/setters.
 */
public class Student {

    private int studentId;
    private String name;
    private String phone;
    private String email;
    private String course;
    private Date joiningDate;

    // Empty constructor - useful when we build the object step by step
    public Student() {
    }

    // Constructor used when we already have all the values (e.g. after adding a student)
    public Student(int studentId, String name, String phone, String email, String course, Date joiningDate) {
        this.studentId = studentId;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.course = course;
        this.joiningDate = joiningDate;
    }

    // Constructor without studentId - used BEFORE inserting a new student
    // (MySQL will generate the student_id automatically)
    public Student(String name, String phone, String email, String course, Date joiningDate) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.course = course;
        this.joiningDate = joiningDate;
    }

    // ---------- Getters and Setters ----------

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public Date getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(Date joiningDate) {
        this.joiningDate = joiningDate;
    }

    // Used to print a student nicely to the console
    @Override
    public String toString() {
        return "Student ID   : " + studentId + "\n" +
               "Name         : " + name + "\n" +
               "Phone        : " + phone + "\n" +
               "Email        : " + email + "\n" +
               "Course       : " + course + "\n" +
               "Joining Date : " + joiningDate + "\n" +
               "-----------------------------------";
    }
}
