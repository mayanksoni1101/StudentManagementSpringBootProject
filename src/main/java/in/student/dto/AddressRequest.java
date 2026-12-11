package in.student.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record AddressRequest(
		
		@NotNull(message = "House Number is required...")
		@Positive(message = "House number must be greater than 0...")
		@Digits(message = "House number must contain 1 to 10 digits...", fraction = 0, integer = 10)
		Integer houseNo,
		
		@NotBlank(message = "Street is required...")
		String street,
		
		@NotBlank(message = "city is required...")
		@Size(max = 30 , min = 3 , message = "City name must contains character between 3 to 30...")
		String city,
		
		@NotBlank(message = "State is required...")
		String state,
		
		@NotNull(message = "Pincode is required...")
		Long pincode,
		
		@NotBlank(message = "Country is required...")
		String country
		) {

}
