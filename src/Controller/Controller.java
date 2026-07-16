package Controller;

import Service.ServiceInt;
import Entity.Student;

import javax.swing.text.html.parser.Entity;

public class Controller {

    private ServiceInt serviceInt;


    public Controller(ServiceInt serviceInt){
        this.serviceInt = serviceInt;
    }

    public  void addStudent(String name, int age){
        Student student = new Student(name, age);
        serviceInt.CreateStudent(student);
        System.out.println("User added successfully:" + " " +name);
    }

    public void listOfStudents(){
        System.out.println("Students count: " + serviceInt.getAllStudent().size());
        serviceInt.getAllStudent().forEach(u -> System.out.println(u.getId() + " - " + u.getId()));


    }

    public void getStudentId(int id){
        Student student = serviceInt.findStudentById(id);
        if ( student != null){
            System.out.println("Found : " + student.getName() + " " + student.getAge() + " " + student.getId());
        } else {
            System.out.println("Student not found");
        }
    }

    public void updateStudent(Student newStudent, int id){
        Student updatedStudent = serviceInt.updateStudent(newStudent, id);

        if (updatedStudent != null){
            System.out.println("Student updated succesfully");
        } else{
            System.out.println("Student not found");
        }
    }

    public void deleteStudent(int id){
        serviceInt.delete(id);
    }





}
