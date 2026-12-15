package in.student.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.student.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long>{
	boolean existsByEmail(String email);
	
	Student findByFirstName(String firstName);
	
	List<Student> findByLastName(String lastName);
}
