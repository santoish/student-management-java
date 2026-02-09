package com.sant.studentManagement;

import java.util.Map;

public class StudentDisplay implements UImanagement {
    public void displayAddStudent(Student student){
        System.out.println("Successfully Added "+student.getName()+" Details");
        System.out.println();
    }

    public void displayException(Exception e){
        System.out.println(e.getMessage());
        System.out.println();
    }

    public void displayMessage(String message){
        System.out.println(message);
    }

    public void displayStudentsList(Student student){
        System.out.println("Student ID : "+student.getId());
        System.out.println("Student Name : "+student.getName());
        System.out.println("Student Age : "+student.getAge());
        System.out.println("Student Department : "+student.getDepartment());
        System.out.println();
    }

    public void displaySearchStudent(Student student){
        System.out.println("You searching Student "+student.getId()+" Details...");
        System.out.println("Student Found");
        System.out.println("-------------");
        displayStudentsList(student);
        System.out.println();
    }

    public void displayStudentMarkList(Student student,Map<String,Double> marksList){
        System.out.println();
        System.out.println(student.getName()+" Marks");
        System.out.println("----------------");
        marksList.forEach((subject,marks)-> System.out.println(subject + " : "+ marks));
        System.out.println();
    }

    public void displayAllStudentMarkList(Map<String,Map<String,Double>> marksData){
        System.out.println("-------------------");
        marksData.forEach((studentName, marksMap) -> {
            System.out.println(("\nStudent: " + studentName));
                marksMap.forEach((subject, marks) ->
                        System.out.println(subject + " : " + marks)
                );
            });
    }
}
