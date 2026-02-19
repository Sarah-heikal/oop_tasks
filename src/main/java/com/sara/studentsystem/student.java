package com.sara.studentsystem;
public class student {
    // static atributes
    static String university = "Menoufia university";
    static int studentCount = 0;
    // atributes
    String name ;
    int ID;
    int grade;
    // static block
    static{
        university = "Menoufia university";
        System.out.println("The university data has been loaded! \n");
    }
    // contstructors
    public student(){
        name  = "Sara";
        grade = 90;
        studentCount++;
        ID = 1000000 + studentCount;
    }
    public student(String n, int g){
        name  = n;
        grade = g;
        studentCount++;
        ID = 1000000 + studentCount;
    }
    public student(student s){
        name  = s.name;
        grade = s.grade;
        studentCount++;
        ID = 1000000 + studentCount;
    }
    // methods
    void displayInfo(){
        System.out.println("Name : " + name + "\nID : " + ID + "\nGrade : " + grade + '\n');
    }
    void updateGrade(int g){
        grade  = g;
    }
    // static mothods 
    public static void uniPrint(){
        System.out.println("University : " + university + '\n');
    }
    public static void countprint(){
        System.out.println("Number of students : " + studentCount + '\n');
    }
    public static void printStudent(student s){
        System.out.println("Name : " + s.name + '\n'
        +"ID : " + s.ID + '\n' 
        +"Grade : " + s.grade + '\n'
        +"University : " + university + '\n');
    }
    public static student createTopStudent(student s){
        s.grade+=10;
        studentCount ++;
        s.ID = 1000000 + studentCount;
        return s;
    }
}
