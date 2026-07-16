package repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import entities.Sales;

public interface SalesRepository extends JpaRepository<Sales,Long>{
    List<Sales> findByCustomerNameContainingIgnoreCase(String customerName);

    List<Sales> findByCourseNameContainingIgnoreCase(String courseName);

    List<Sales> findByPaymentStatus(String paymentStatus);
	

    List<Sales> findBySaleDateBetween(LocalDate startDate, LocalDate endDate);
    
    //Chart
    @Query("SELECT COUNT(s) FROM Sales s")
    Long getTotalSales();

    @Query("SELECT COALESCE(SUM(s.totalAmount), 0) FROM Sales s")
    Double getTotalRevenue();

    @Query("SELECT COALESCE(SUM(s.totalAmount), 0) FROM Sales s WHERE s.paymentStatus='Paid'")
    Double getPaidAmount();

    @Query("SELECT COALESCE(SUM(s.totalAmount), 0) FROM Sales s WHERE s.paymentStatus='Pending'")
    Double getPendingAmount();
    
    @Query("""
        SELECT MONTHNAME(s.saleDate),
               COUNT(s),
               SUM(s.totalAmount)
        FROM Sales s
        GROUP BY MONTH(s.saleDate), MONTHNAME(s.saleDate)
        ORDER BY MONTH(s.saleDate)
    """)
    List<Object[]> getMonthlyReport();

    
    @Query("""
    	    SELECT s.courseName, SUM(s.totalAmount)
    	    FROM Sales s
    	    GROUP BY s.courseName
    	""")
    	List<Object[]> getCourseWiseRevenue();

    	@Query("""
    	    SELECT s.paymentStatus, COUNT(s), SUM(s.totalAmount)
    	    FROM Sales s
    	    GROUP BY s.paymentStatus
    	""")
    	List<Object[]> getPaymentStatusReport();
    
	}

