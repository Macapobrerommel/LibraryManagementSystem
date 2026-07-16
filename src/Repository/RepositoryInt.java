package Repository;

import Entity.Book;
import Entity.Student;

import java.util.List;

public interface RepositoryInt {
    public void addStudent(Student student);
    List<Student> findALl();
    Student findById(int id);
    public void delete(int id);
    public Student updateStudent(Student existingStudent, int id);
}
