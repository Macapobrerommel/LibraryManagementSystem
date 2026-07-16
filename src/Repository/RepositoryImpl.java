package Repository;

import Entity.Book;
import Entity.Student;

import java.util.ArrayList;
import java.util.List;

public class RepositoryImpl implements RepositoryInt {

    private List<Student> students = new ArrayList<>();

    @Override
    public void addStudent(Student student) {
        students.add(student);
    }

    @Override
    public List<Student> findALl() {
        return students;
    }

    @Override
    public Student findById(int id) {
        return students.stream().filter(p -> p.getId() == id).findFirst().orElseThrow(() -> new IllegalArgumentException("This student doesn't exist"));
    }

    @Override
    public void delete(int id) {
        students.removeIf(p -> p.getId() == id);
    }

    @Override
    public Student updateStudent(Student existingStudent, int id ) {

        Student existing = findById(id);

        if (existing == null){
            return null;
        }

        existing.setName(existingStudent.getName());
        existing.setAge(existingStudent.getAge());


        return existing;
    }


}
