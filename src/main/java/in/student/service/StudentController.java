package in.student.service;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import in.student.dto.StudentRequest;
import in.student.dto.StudentResponse;
import in.student.entity.Student;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/students")
public class StudentController {
	
	private StudentService studentService;
	
	@PostMapping
	public StudentResponse registerStudent( @RequestBody StudentRequest request) {
		return studentService.createStudent(request);
	}
	
	@GetMapping
	public List<StudentResponse> fetchAllStudents(@RequestParam int page , int size) {
		List<StudentResponse> response = studentService.getAllStudents(page, size);
		return response;
	}
	
	@GetMapping("/{id}")
	public Optional<Student> fetchStudentById(@PathVariable Long id) {
		return studentService.getStudentById(id);
	}
	
	@PutMapping
	public StudentResponse updateStudentById(@RequestBody Student request) {
		return studentService.updateStudent(request);
	}
	
	@DeleteMapping("/{id}")
	public String deleteStudentById(@PathVariable Long id) {
		studentService.deleteStudent(id);
		return "Student with id : " + id + " is deleted.";
	}
	
	@GetMapping("/search/by-name")
	public StudentResponse fetchStudentByName(@RequestParam String name) {
		return studentService.getStudentByName(name);
	}
	
}
