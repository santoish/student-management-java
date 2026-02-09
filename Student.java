package com.sant.studentManagement;

import java.util.LinkedHashMap;
import java.util.Map;

public class Student extends Person{
    private String department;
//    double marks;
    private Map<String,Double> markList = new LinkedHashMap<>();

    public Student(int id, String name, int age, String department) {
        super(id, name, age);
        this.department = department;

    }


//    public int getId(){return this.id;}
//    public String getName(){return this.name;}
//    public int getAge(){return this.age;}
    public String getDepartment(){return this.department;}
//    public double getMarks(){return this.marks;}
    public Map<String, Double> getMarkList(){return this.markList;}

    public void setName(String name){this.name = name;}
    public void setAge(int age){
        if(age > 5 && age < 100){
            this.age = age;
            return;
        }
        throw new SchoolExceptions.InvalidStudentException("Age");
    }
    public void setDepartment(String dept){this.department = dept;}
//    public void setMarks(double marks) {this.marks = marks;}

}
