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
	
	@PutMapping("/{id}")
	public StudentResponse updateStudentById(@PathVariable Long id , @RequestBody StudentRequest request) {
		Optional<Student> student =  studentService.getStudentById(id);
		if(student.isEmpty()) {
			throw new IllegalArgumentException("Student not found With id : " + id);
		}
		else {
			return studentService.createStudent(request);
		}
	}
	
	@DeleteMapping("/{id}")
	public void deleteStudentById() {
		
	}
	
	@GetMapping("/search?name=")
	public StudentResponse fetchStudentByName() {
		return null;
	}
	
}
