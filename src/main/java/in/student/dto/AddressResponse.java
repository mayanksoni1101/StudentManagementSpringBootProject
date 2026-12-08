package in.student.dto;

public record AddressResponse(
		Integer houseNo,
		String street,
		String city,
		String state,
		Long pincode,
		String country
		) {

}
