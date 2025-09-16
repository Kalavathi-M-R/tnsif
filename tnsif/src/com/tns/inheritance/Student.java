package com.tns.inheritance;

public class Student extends Person {
    private int rollNo;
    private String course;
    private String branch;

    // Default constructor
    public Student() {}

    // Parameterized constructor (also calls Person constructor)
    public Student(String name, int age, String city, int rollNo, String course, String branch) {
        super(name, age, city); // call parent class constructor
        this.rollNo = rollNo;
        this.course = course;
        this.branch = branch;
    }

    @Override
    public String toString() {
        return "Student [rollNo=" + rollNo + ", course=" + course + ", branch=" + branch +
               ", name=" + getName() + ", age=" + getAge() + ", city=" + getCity() + "]";
    }
}
