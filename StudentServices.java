package com.sant.studentManagement;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StudentServices implements StudentManagement, ValidationRules {

    public boolean isValidStudent(School school,Student student) {
        // Check for duplicate ID (only when list is not empty)
        if (!school.getStudentsList().isEmpty()) {
            for (Student s : school.getStudentsList()) {
                if (student.getId() == s.getId()) {
                    throw new SchoolExceptions.DuplicateStudentException(student.getId());
                }
            }
        }

        // Validate age
        if (student.getAge() <= 5 || student.getAge() >= 100) {
            if (!school.getStudentsList().isEmpty()) {
                throw new SchoolExceptions.InvalidStudentException("Age");
            }
            return false;
        }

        // Validate name
        if (student.getName() == null || student.getName().isEmpty()) {
            if (!school.getStudentsList().isEmpty()) {
                throw new SchoolExceptions.InvalidStudentException("Name");
            }
            return false;
        }

        // Validate department
        if (student.getDepartment() == null || student.getDepartment().isEmpty()) {
            if (!school.getStudentsList().isEmpty()) {
                throw new SchoolExceptions.InvalidStudentException("Department");
            }
            return false;
        }

        return true;
    }

    public void addStudent(School school,Student student){

        boolean isValid = isValidStudent(school,student);

        if(isValid){
            school.getStudentsList().add(student);
        }
    }


    public void removeStudent(School school,Student student){
        for (Student student1 : school.getStudentsList()){
            if(student.getId() == student1.getId()){
                school.getStudentsList().removeIf(s->s.getId() == student1.getId());
                return;
            }
        }
        throw new SchoolExceptions.StudentNotFoundException(student.getId());
    }


    public List<Student> getAllStudents(School school){
        if(school.getStudentsList().isEmpty()){
            throw new SchoolExceptions("Empty List");
        }
        return new ArrayList<>(school.getStudentsList());
    }

    public Student searchStudent(School school,int id){
        System.out.println();
        for(Student student : school.getStudentsList()){
            if(student.getId() == id){
                return student;
            }
        }
        throw new SchoolExceptions.StudentNotFoundException(id);
    }

    public void updateStudentName(School school,int id,String name){
        for(Student student : school.getStudentsList()){
            if(student.getId() == id){
                student.setName(name);
                return;
            }
        }
        throw new SchoolExceptions.StudentNotFoundException(id);
    }

    public void updateStudentAge(School school,int id,int age){
        for(Student student : school.getStudentsList()){
            if(student.getId() == id){
                student.setAge(age);
                return;
            }
        }
        throw new SchoolExceptions.StudentNotFoundException(id);

    }

    public void updateStudentDepartment(School school,int id,String department){
        for(Student student : school.getStudentsList()){
            if(student.getId() == id){
                student.setDepartment(department);
                return;
            }
        }
        throw new SchoolExceptions.StudentNotFoundException(id);

    }

    public boolean uploadMarksfromTeacher(School school,int studentID, double marks,String subject){
        for(Student student: school.getStudentsList()){
            if(student.getId() == studentID){
                student.getMarkList().put(subject,marks);
                return true;
            }
        }
        throw new SchoolExceptions.StudentNotFoundException(studentID);
    }

    public Map<String,Double> studentMarkList(Student student){
        if(!student.getMarkList().isEmpty()){
            return student.getMarkList();
        }
        throw new SchoolExceptions.MarksNotUploaded();
    }

    public Map<String,Map<String, Double>> allStudentMarksList(School school){
        if(school.getStudentsList().isEmpty()){
            throw new SchoolExceptions("Students List Empty");
        }
        Map<String,Map<String, Double>> result = new LinkedHashMap<>();
        for(Student student : school.getStudentsList()){
            try{
                result.put(student.getName(),studentMarkList(student));
            }catch (SchoolExceptions.MarksNotUploaded e){
                continue;
            }
        }
        return result;
    }

}
