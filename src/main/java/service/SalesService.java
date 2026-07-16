package service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import entities.Sales;
import repository.SalesRepository;

@Service
public class SalesService {

    @Autowired
    private SalesRepository salesRepository;

    // Save Sale
    public void saveSale(Sales sale) {
        salesRepository.save(sale);
    }

    // Get All Sales
    public List<Sales> getAllSales() {
        return salesRepository.findAll();
    }

    // Get Sale By Id
    public Sales getSaleById(Long saleId) {
        return salesRepository.findById(saleId).orElse(null);
    }

    // Update Sale
    public void updateSale(Sales sale) {
        salesRepository.save(sale);
    }

    // Delete Sale
    public void deleteSale(Long saleId) {
        salesRepository.deleteById(saleId);
    }
    
    public List<Sales> searchCustomer(String name) {
        return salesRepository.findByCustomerNameContainingIgnoreCase(name);
    }

    public List<Sales> searchCourse(String course) {
        return salesRepository.findByCourseNameContainingIgnoreCase(course);
    }
    
    public List<Sales> getByStatus(String status) {
        return salesRepository.findByPaymentStatus(status);
    }
    
    //Chart
    
    public Long getTotalSales() {
        return salesRepository.getTotalSales();
    }

    public Double getTotalRevenue() {
        return salesRepository.getTotalRevenue();
    }

    public Double getPaidAmount() {
        return salesRepository.getPaidAmount();
    }

    public Double getPendingAmount() {
        return salesRepository.getPendingAmount();
    }

    public List<Object[]> getMonthlyReport() {
        return salesRepository.getMonthlyReport();
    }
    public List<Object[]> getCourseWiseRevenue() {
        return salesRepository.getCourseWiseRevenue();
    }

    public List<Object[]> getPaymentStatusReport() {
        return salesRepository.getPaymentStatusReport();
    }
}