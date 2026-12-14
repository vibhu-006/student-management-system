package com.student;


public class Student {

    int id;
    String name;
    int age;
    String course;
    private String unusedAddress;

    public Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public void displayDetails() {
        System.out.println("Student ID: " + id);
        //System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
    }

    public static void main(String[] args) {
        int a =10;
        if(a=a){
            System.out.print("FAhh");
        }else{
            System.out.print("fahFAhh");}
            

        Student s1 = new Student(101, "Rahul", 21, "Java");
        s1.displayDetails();

    }
}
