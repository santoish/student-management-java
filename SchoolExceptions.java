package com.sant.studentManagement;

public class SchoolExceptions extends RuntimeException{
    SchoolExceptions(String message){
        super(message);
    }
    SchoolExceptions(String message, Throwable cause){
        super(message,cause);
    }

    //
    public static class StudentNotFoundException extends  SchoolExceptions{

        private int studentId;
        StudentNotFoundException(int studentId) {
            super("Student Not Found for "+studentId);
            this.studentId = studentId;
        }

        int getStudentId(){return this.studentId;}

    }

    public static class DuplicateStudentException extends SchoolExceptions{
        private int  studentId;
        public DuplicateStudentException(int studentId){
            super("The given Student ID " + studentId+ " is already Exist");
            System.out.println("Try again other ID");
            this.studentId = studentId;
        }
        int getStudentId(){return this.studentId;}
    }

    public static class InvalidStudentException extends SchoolExceptions{

        private String field;
        InvalidStudentException(String field) {
            super("Invalid field : "+field);
//            System.out.println("The "+ field +" Field is Empty or Invalid");
            this.field = field;
        }
        String getField(){return this.field;}
    }

    public static class MarksNotUploaded extends SchoolExceptions{
        MarksNotUploaded(){
            super("Marks Not Uploaded for this Student");
        }
    }
}
