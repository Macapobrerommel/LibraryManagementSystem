package Service;

import Entity.Student;
import Repository.RepositoryInt;

import java.util.List;

public class ServiceIMpl implements ServiceInt{


    private RepositoryInt repositoryInt;

    public ServiceIMpl(RepositoryInt repositoryInt){
        this.repositoryInt = repositoryInt;
    }

    @Override
    public void CreateStudent(Student student) {

        if (student.getName() == null){
            throw new IllegalArgumentException("Name cannot be Empty");
        }
        if (student.getAge() == 0){
            throw new IllegalArgumentException("Age cannot be Empty");
        }

        repositoryInt.addStudent(student);

    }

    @Override
    public List<Student> getAllStudent() {
        return repositoryInt.findALl();
    }

    @Override
    public Student findStudentById(int id) {
        return repositoryInt.findById(id);
    }

    @Override
    public void delete(int id) {
        repositoryInt.delete(id);
    }

    @Override
    public Student updateStudent(Student updateStudent, int id) {

        if (updateStudent.getName() == null || updateStudent.getName().isEmpty()){
            throw new IllegalArgumentException("Name cannot be empty");
        }

        if (updateStudent.getAge() <= 0){
            throw new IllegalArgumentException("Invalid Age");
        }
        return repositoryInt.updateStudent(updateStudent,id);
    }
}
