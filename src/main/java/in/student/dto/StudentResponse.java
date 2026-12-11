package in.student.dto;

import java.time.Instant;
import java.time.LocalDate;

import in.student.enums.Gender;

public record StudentResponse(
		Long id,
		String firstName,
		String lastName,
		String email,
		String phone,
		Gender gender,
		LocalDate dob,
		AddressResponse address,
		Instant createdAt,
		Instant updatedAt
		) {

}
