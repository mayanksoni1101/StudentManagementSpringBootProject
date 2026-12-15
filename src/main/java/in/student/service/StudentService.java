package in.student.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import in.student.dto.AddressResponse;
import in.student.dto.StudentRequest;
import in.student.dto.StudentResponse;
import in.student.entity.Address;
import in.student.entity.Student;
import in.student.exception.DuplicateEmailException;
import in.student.repository.StudentRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class StudentService {
	private StudentRepository studentRepository;
	public StudentResponse createStudent(StudentRequest request) {
		if(studentRepository.existsByEmail(request.email().trim())) {
			throw new DuplicateEmailException("Student already exists with email : " + request.email());
		}
		Student student = new Student();
		student.setFirstName(request.firstName());
		student.setLastName(request.lastName());
		student.setEmail(request.email());
		student.setGender(request.gender());
		student.setDob(request.dob());
		student.setAddress(request.address());
		student.setPhone(request.phone());
		Student savedStudent = studentRepository.save(student);
		return mapToResponse(savedStudent);
		
}
	
	public List<StudentResponse> getAllStudents(int page , int size){
		Page<Student> pageResponse = studentRepository.findAll(PageRequest.of(page, size));
		List<StudentResponse> response = new ArrayList<StudentResponse>();
		for(Student student : pageResponse.getContent()) {
			response.add(mapToResponse(student));
		}
		return response;
	}
	
	public Optional<Student> getStudentById(Long id) {
		 Optional<Student> response =  studentRepository.findById(id);
		 return response;
	}
	
	private AddressResponse  mapToAddressResponse(Address address) {

	    return new AddressResponse(
	        address.getHouseNo(),
	        address.getStreet(),
	        address.getCity(),
	        address.getState(),
	        address.getPincode(),
	        address.getCountry()
	    );
	}
	
	private StudentResponse mapToResponse(Student student) {
		 return new StudentResponse(student.getId() , 
					student.getFirstName() , 
					student.getLastName(),
					student.getEmail() ,
					student.getPhone() ,
					student.getGender() ,
					student.getDob() ,
					 mapToAddressResponse(student.getAddress()) ,
					student.getCreatedAt(),
					student.getUpdatedAt());
	}
	
	public StudentResponse updateStudent(Student student) {
		Long id  = student.getId();
		Optional<Student> s =  getStudentById(id);
		if(s.isEmpty()) {
			throw new IllegalArgumentException("Student not found With id : " + id);
		}
		else {
			studentRepository.save(student);
			return mapToResponse(student);
		}
	}
	
	public void deleteStudent(Long id) {
		studentRepository.deleteById(id);
	}
	
	public StudentResponse getStudentByName(String name) {
		return mapToResponse(studentRepository.findByFirstName(name));
	}
}
