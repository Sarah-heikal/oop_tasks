package com.sara.studentsystem;
public class StudentSystem {
    public static void main(String[] args) {
        student s1 = new student("Salma" , 90);
        student s2 = new student();
        student s3 = new student(s1);
        s1.displayInfo();
        s1.updateGrade(100);
        s1.displayInfo();
        student.uniPrint();
        student.countprint();
        student s4 = student.createTopStudent(s2);
        student.printStudent(s4);
        student.countprint();
    }
}
