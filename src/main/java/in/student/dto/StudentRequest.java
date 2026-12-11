package in.student.dto;

import java.time.LocalDate;

import in.student.entity.Address;
import in.student.enums.Gender;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record StudentRequest (
		
		@NotBlank(message = "First Name is required...")
		@Size(max = 50 , min = 2 , message = "First name length should be between 2 to 50 characters...")
		String firstName,
		
		@Size(max = 50 , message = "Last name can not exceed 50 characters...")
		String lastName,
		
		@NotBlank(message = "Email is required...")
		@Email(message = "Enter valid email address...")
		@Size(max = 100 , min = 12)
		String email,
		
		@NotBlank(message = "Phone number is required...")
		@Pattern(regexp = "^[0-9]{10}$" , message = "Phone number must contain excatly 10 digits...")
		String phone ,
		
		@NotNull(message = "Date Of Birth is required...")
		@Past(message = "Date Of Birth must be the past...")
		LocalDate dob ,
		
		@NotBlank(message = "Gender is required...")
		Gender gender,
		
		@NotNull(message = "Address is required...")
		Address address
		
		) {}
