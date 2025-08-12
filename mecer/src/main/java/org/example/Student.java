package org.example;

public class Student {

    private String name;
     private String id;
    private int age;
    private int grade;


    public Student(){}

    public Student(String name, String id, int age, int grade) {
        this.name = name;
        this.id = id;
        this.age = age;
        this.grade = grade;

    }


    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }



public void display() {
    System.out.println("Name: " + name + ", ID: " + id +
            ", Age: " + age + ", Grade: " + grade);
}
}
