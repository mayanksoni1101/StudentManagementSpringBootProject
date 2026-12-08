package in.student.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record CourseRequest(
		
		@NotBlank(message = "Course Name is required...")
		@Size(max = 100 ,  min = 5 , message = "Course Name must contains characters between 5 to 100...")
		String courseName,
		
		@NotBlank(message = "Course Code is required...")
		@Size(max = 20 , min = 5 , message = "Course Code must conatain characters between 5 to 20...")
		String courseCode,
		
		@Size(max = 500 , message = "Description must not exceed 500 characters...")
		String description,
		
		@NotNull(message = "Duration is required...")
		@Positive(message = "Duration must be greater than 0...")
		Integer durationInMonths,
		
		@NotNull(message = "Fees is required...")
		@PositiveOrZero(message = "Fees must be greater than 0...")
		Double fees,
		
		@NotNull(message = "Maximum Students is required...")
		@Positive(message = "Max Student must be greater than 0...")
		Integer maxStudents
		
		) {

}
