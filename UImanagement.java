package com.sant.studentManagement;

import java.util.Map;

public interface UImanagement {
    void displayAddStudent(Student student);
    void displayException(Exception e);
    void displayMessage(String message);
    void displayStudentsList(Student student);
    void displaySearchStudent(Student student);
    void displayStudentMarkList(Student student, Map<String,Double> marksList);
    void displayAllStudentMarkList(Map<String,Map<String,Double>> marksData);
}
