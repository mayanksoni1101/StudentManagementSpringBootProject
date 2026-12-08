package in.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.student.entity.Address;

public interface AddressRepository extends JpaRepository<Address, Integer>{

}
