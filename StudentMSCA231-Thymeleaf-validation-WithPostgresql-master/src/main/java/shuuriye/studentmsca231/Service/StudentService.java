package shuuriye.studentmsca231.Service;

import org.springframework.stereotype.Service;
import shuuriye.studentmsca231.Model.Address;
import shuuriye.studentmsca231.Model.Student;
import shuuriye.studentmsca231.Repository.StudentRepository;
import shuuriye.studentmsca231.dto.StudentRequest;
import shuuriye.studentmsca231.dto.StudentResponse;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // Get all students
    public Collection<StudentResponse> getAllStudents() {

        List<Student> students = repository.findAll();

        return students.stream()
                .map(StudentResponse::from)
                .collect(Collectors.toList());
    }

    // Get student by id
    public StudentResponse getStudentById(Long id) {

        Student student = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        return StudentResponse.from(student);
    }

    // Create student
    public StudentResponse createStudent(StudentRequest request) {

        Student student = new Student();

        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setPasscode("12345"); // ama waxaad samayn kartaa passcode gaar ah
        student.setCourses(request.getCourses());

        Address address = new Address();
        address.setStreet(request.getAddress().getStreet());
        address.setCity(request.getAddress().getCity());

        student.setAddress(address);

        Student savedStudent = repository.save(student);

        return StudentResponse.from(savedStudent);
    }

    // Update student
    public StudentResponse updateStudent(StudentRequest request) {

        Student student = repository.findById(request.getId())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setCourses(request.getCourses());

        student.getAddress().setStreet(request.getAddress().getStreet());
        student.getAddress().setCity(request.getAddress().getCity());

        Student updatedStudent = repository.save(student);

        return StudentResponse.from(updatedStudent);
    }

    // Delete student
    public void deleteStudent(Long id) {

        repository.deleteById(id);

    }

}