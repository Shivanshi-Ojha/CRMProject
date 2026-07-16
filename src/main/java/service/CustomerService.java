package service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import entities.Customer;
import repository.CustomerRepository;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository repository;

    public Customer saveCustomer(Customer customer) {
        return repository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    public Customer getCustomer(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteCustomer(Long id) {
        repository.deleteById(id);
    }

    // Search by Name
    public List<Customer> searchByName(String name) {
        return repository.findByCustomerNameContainingIgnoreCase(name);
    }

    // Search by Phone
    public List<Customer> searchByPhone(String phone) {
        return repository.findByPhoneContaining(phone);
    }

    // Search by Email
    public List<Customer> searchByEmail(String email) {
        return repository.findByEmailContainingIgnoreCase(email);
    }

    // Filter by Status
    public List<Customer> filterByStatus(String status) {
        return repository.findByStatus(status);
    }
    
    public List<Customer> searchCustomer(String keyword) {
        return repository.findByCustomerNameContainingIgnoreCaseOrPhoneContainingOrEmailContainingIgnoreCase(
                keyword, keyword, keyword);
    }

    public List<Customer> getCustomersByStatus(String status) {
        return repository.findByStatus(status);
    }

    public List<Customer> sortNewest() {
        return repository.findAllByOrderByRegistrationDateDesc();
    }

    public List<Customer> sortOldest() {
        return repository.findAllByOrderByRegistrationDateAsc();
    }
    
    public long countCustomers() {
        return repository.count();
    }
}