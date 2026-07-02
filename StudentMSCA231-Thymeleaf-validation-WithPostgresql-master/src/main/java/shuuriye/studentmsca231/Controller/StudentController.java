package shuuriye.studentmsca231.Controller;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import shuuriye.studentmsca231.Service.StudentService;
import shuuriye.studentmsca231.Validation.ValidationGroups;
import shuuriye.studentmsca231.dto.StudentRequest;
import shuuriye.studentmsca231.dto.StudentResponse;

import java.util.Collection;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Get all students
    @GetMapping
    public Collection<StudentResponse> getStudents() {
        return studentService.getAllStudents();
    }

    // Get student by ID
    @GetMapping("/{id}")
    public StudentResponse getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    // Create new student
    @PostMapping
    public StudentResponse createStudent(
            @Validated(ValidationGroups.Create.class)
            @RequestBody StudentRequest studentRequest) {

        return studentService.createStudent(studentRequest);
    }

    // Update student
    @PutMapping("/{id}")
    public StudentResponse updateStudent(
            @PathVariable Long id,
            @Validated(ValidationGroups.Update.class)
            @RequestBody StudentRequest studentRequest) {

        studentRequest.setId(id);
        return studentService.updateStudent(studentRequest);
    }

    // Delete student
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }
}