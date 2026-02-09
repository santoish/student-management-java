package com.sant.studentManagement;

import java.util.Map;

public class Main {
    public static void main(String[] args) {
        School school = new School();
        Student sant = new Student(101,"Santhosh",19,"BCA");
        Student bala = new Student(102,"",19,"BCA");
        Student sam = new Student(103,"Sam",19,"");
        Student sant2 = new Student(101,"Santhosh",19,"BCA");
        Student sri = new Student(104,"Sri Ram Kumar",19,"BCA");
        Student balaganesh = new Student(102,"Bala Ganesh",19,"BCA");
        Student samuvel = new Student(103,"Sam",19,"BCA");

        Student[] students = {sant,bala,sam,sant2,sri,balaganesh,samuvel};
        UImanagement studentDisplay = new StudentDisplay();
        StudentManagement studentServices = new StudentServices();



        //Adding Student
        studentDisplay.displayMessage("Adding Students...");
        for(Student student : students){
            try{
                studentServices.addStudent(school,student);
                studentDisplay.displayAddStudent(student);
            }catch (SchoolExceptions.DuplicateStudentException e){
                studentDisplay.displayException(e);
            } catch (SchoolExceptions.InvalidStudentException e){
                studentDisplay.displayException(e);
            }
        }

        //Total Student Print

        studentDisplay.displayMessage("Student List");
        studentDisplay.displayMessage("------------");
        for (Student student : studentServices.getAllStudents(school)){
            studentDisplay.displayStudentsList(student);
        }

        //Remove Student

        studentDisplay.displayMessage("Removing Student...");
        try{
            studentServices.removeStudent(school,sri);
            studentDisplay.displayMessage("Student "+sri.getName()+" Removed Successfully");
        }
        catch (SchoolExceptions.StudentNotFoundException e){
            studentDisplay.displayException(e);
        }


        // Student Search

        try {
            Student student = studentServices.searchStudent(school,103);
            studentDisplay.displaySearchStudent(student);
        }catch (SchoolExceptions.StudentNotFoundException e){
            studentDisplay.displayException(e);
        }


        // Name Update

        try{
            studentServices.updateStudentName(school,101,"Santhosh G");
            studentDisplay.displayMessage("Name updated Successfully");
        }catch (SchoolExceptions.StudentNotFoundException e){
            studentDisplay.displayException(e);
        }


        // Age Update

        try{
            studentServices.updateStudentAge(school,104,20);
            studentDisplay.displayMessage("Age updated Successfully");
        }catch (SchoolExceptions.StudentNotFoundException e){
            studentDisplay.displayException(e);
        }


        //Teacher Creation

        Teacher maryDS = new Teacher(100,"Mary",26,"Data Science");
        Teacher helenCPP = new Teacher(1002,"Helen",28,"C++");
        Teacher akshayaRDBMS = new Teacher(1003,"Akshaya",25,"RDMBS");
        Teacher kuralDSA = new Teacher(1004,"Kural",23,"DSA");
        Teacher malarJava = new Teacher(1004,"Malar",24,"Java");


        //Mark Upload

        try{
            maryDS.uploadMarkstoSchool(studentServices,school,101,95);
            helenCPP.uploadMarkstoSchool(studentServices,school,101,96);
            akshayaRDBMS.uploadMarkstoSchool(studentServices,school,101,90);
            kuralDSA.uploadMarkstoSchool(studentServices,school,101,98);
            malarJava.uploadMarkstoSchool(studentServices,school,101,100);

            studentDisplay.displayMessage("Marks Uploaded");
        }catch (SchoolExceptions.StudentNotFoundException e){
            studentDisplay.displayException(e);
        }


        //Mark Upload

        try{
            maryDS.uploadMarkstoSchool(studentServices,school,102,100);
            helenCPP.uploadMarkstoSchool(studentServices,school,102,89);
            akshayaRDBMS.uploadMarkstoSchool(studentServices,school,102,90);
            kuralDSA.uploadMarkstoSchool(studentServices,school,102,95);
            malarJava.uploadMarkstoSchool(studentServices,school,102,100);
            studentDisplay.displayMessage("Marks Uploaded");
        }catch (SchoolExceptions.StudentNotFoundException e){
            studentDisplay.displayException(e);
        }

        //One Student Mark List

        try{
            Map<String, Double> marksList = studentServices.studentMarkList(sant);
            studentDisplay.displayStudentMarkList(sant,marksList);
        }catch (SchoolExceptions.MarksNotUploaded e){
            studentDisplay.displayException(e);
        }


        // Total  Students Marks List

        studentDisplay.displayMessage("All Students Mark List");
        try{
            Map<String,Map<String,Double>> marksData = studentServices.allStudentMarksList(school);
            studentDisplay.displayAllStudentMarkList(marksData);

        }catch (SchoolExceptions.MarksNotUploaded e){
            studentDisplay.displayException(e);
        }

    }
}
