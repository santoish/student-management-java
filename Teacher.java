package com.sant.studentManagement;

public class Teacher extends Person implements TeacherManagement {

    private String teacherSubject;

    public Teacher(int id, String name, int age, String teacherSubject) {
        super(id, name, age);
        this.teacherSubject = teacherSubject;
    }



     public void uploadMarkstoSchool(StudentManagement studentServices,School school,int studentid,double marks){
        boolean updated = studentServices.uploadMarksfromTeacher(school,studentid,marks,this.teacherSubject);
        if(updated){
            return;
        }
        throw new SchoolExceptions.MarksNotUploaded();
    }

}
