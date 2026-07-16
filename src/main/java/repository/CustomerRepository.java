package repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import entities.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    List<Customer> findByCustomerNameContainingIgnoreCase(String customerName);

    List<Customer> findByPhoneContaining(String phone);

    List<Customer> findByEmailContainingIgnoreCase(String email);

    List<Customer> findByStatus(String status);

    // Search by Name OR Phone OR Email
    List<Customer> findByCustomerNameContainingIgnoreCaseOrPhoneContainingOrEmailContainingIgnoreCase(
            String customerName, String phone, String email);

    // Sort by Registration Date
    List<Customer> findAllByOrderByRegistrationDateDesc();

    List<Customer> findAllByOrderByRegistrationDateAsc();
}