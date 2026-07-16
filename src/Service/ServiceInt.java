package Service;

import Entity.Student;

import java.util.List;

public interface ServiceInt {
    public void CreateStudent(Student student);
    List<Student> getAllStudent();
    Student findStudentById(int id);
    public void delete(int id);
    public Student updateStudent(Student updateStudent, int id);
}
