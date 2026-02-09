package com.sant.studentManagement;

import java.util.List;
import java.util.Map;

public interface StudentManagement {
    void addStudent(School school, Student student);
    void removeStudent(School school,Student student);
    List<Student> getAllStudents(School school);
    Student searchStudent(School school,int id);
    void updateStudentName(School school,int id,String name);
    void updateStudentAge(School school,int id,int age);
    void updateStudentDepartment(School school,int id,String department);
    boolean uploadMarksfromTeacher(School school,int studentID, double marks,String subject);
    Map<String,Double> studentMarkList(Student student);
    Map<String,Map<String, Double>> allStudentMarksList(School school);
}
