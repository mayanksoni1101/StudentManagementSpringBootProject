package in.student.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record EnrollmentRequest(
		
		@NotNull(message = "Student Id is required...")
		@Positive(message = "Student id must be greater than 0...")
		Long studentId,
		
		@NotNull(message = "Course Id is required...")
		@Positive(message = "Course id must be greater than 0...")
		Long courseId
		) {

}
