package in.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.student.entity.Enrollment;

public interface EnrollmentRepositroy extends JpaRepository<Enrollment, Long>{

}
