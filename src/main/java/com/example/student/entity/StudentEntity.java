package com.example.student.entity;

import jakarta.persistence.*;

@Entity
@Table(name="student")
public class StudentEntity {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int rollno;

    @Column(name="student_name")
    private String name;

    @Column(name="student_percentage")
    private float percentage;

    @Column(name="student_branch")
    private String branch;

    // 🔥 REQUIRED Default Constructor
    public StudentEntity() {
    }

    // Parameterized Constructor
    public StudentEntity(String name, float percentage, String branch) {
        this.name = name;
        this.percentage = percentage;
        this.branch = branch;
    }

    @Override
    public String toString() {
        return "StudentEntity [rollno=" + rollno + ", name=" + name +
               ", percentage=" + percentage + ", branch=" + branch + "]";
    }

    // Getters and Setters

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPercentage() {
        return percentage;
    }

    public void setPercentage(float percentage) {
        this.percentage = percentage;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }
}