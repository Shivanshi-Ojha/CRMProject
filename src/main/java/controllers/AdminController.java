package controllers;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import entities.Course;
import entities.Customer;
import entities.Employee;
import entities.Feedback;
import entities.Sales;
import service.CourseService;
import service.CustomerService;
import service.EmployeeService;
import service.FeedbackService;
import service.SalesService;


@Controller
public class AdminController 
{
	private String UPLOAD_DIR = "src/main/resources/static/uploads/";
	private String IMAGE_URL = "http://localhost:8080/uploads/";
	
	@Autowired
	private CourseService courseService;
	
	@GetMapping("/logoutAdmin")
	public String logout(SessionStatus sessionStatus)
	{
		sessionStatus.setComplete();
		return "admin-login";
	}
	
	@GetMapping("/adminLogin")
	public String dashboard(Model model) {

	    model.addAttribute("totalCourses", courseService.countCourses());
	    model.addAttribute("totalCustomers", customerService.countCustomers());
	    model.addAttribute("totalEmployees", employeeService.countEmployees());
	    model.addAttribute("totalRevenue", salesService.getTotalRevenue());

	    model.addAttribute("monthlyRevenue", salesService.getMonthlyReport());
	    return "admin-profile";
	}
	
	@PostMapping("/adminLoginForm")
	public String adminLoginForm(@RequestParam("adminemail") String aemail, @RequestParam("adminpass") String apass, Model model)
	{
		if(aemail.equals("admin@gmail.com") && apass.equals("admin123"))
		{
			return "admin-profile";
		}
		else
		{
			model.addAttribute("errorMsg", "Invalid email id or password");
			return "admin-login";
		}
	}
	
	@GetMapping("/adminProfile")
	public String openAdminProfilePage()
	{
		return "admin-profile";
	}
	
	@GetMapping("/courseManagement")
	public String openCourseManagementPage(Model model)
	{
		List<Course> coursesList = courseService.getAllCourseDetails();
		
		model.addAttribute("coursesList", coursesList);
		
		return "course-management";
	}
	//---------------add course starts-----------------------------
		@GetMapping("/addCourse")
		public String openAddCoursePage(Model model)
		{
			model.addAttribute("course", new Course());
			return "add-course";
		}
		
		@PostMapping("/addCourseForm")
		public String addCourseForm(@ModelAttribute("course") Course course, @RequestParam("courseImg") MultipartFile courseImg, Model model)
		{
			try
			{
				courseService.addCourse(course, courseImg);
				model.addAttribute("successMsg", "Course added successfully");
			}
			catch(Exception e)
			{
				e.printStackTrace();
				model.addAttribute("errorMsg", "Course not added due to some error");
			}
			return "add-course";
		}
		//---------------add course ends-----------------------------
		
		
		//---------------edit course starts-----------------------------
		@GetMapping("/editCourse")
		public String openEditCoursePage(@RequestParam("courseName") String courseName, Model model) {

		    Course course = courseService.getCourseDetails(courseName);

		    model.addAttribute("course", course);
		    model.addAttribute("newCourseObj", new Course());
		    
		    return "edit-course";
		}
		
		@PostMapping("/updateCourseDetailsForm")
		public String updateCourseDetailsForm(@ModelAttribute("newCourseObj") Course newCourseObj, @RequestParam("courseImg") MultipartFile courseImg, RedirectAttributes redirectAttributes)
		{
			try
			{
				Course oldCourseObj = courseService.getCourseDetails(newCourseObj.getName());
				newCourseObj.setId(oldCourseObj.getId());
				
				if(!courseImg.isEmpty())
				{
					String imgName = courseImg.getOriginalFilename();
					Path imgPath = Paths.get(UPLOAD_DIR+imgName);
					Files.write(imgPath, courseImg.getBytes());
					
					String imgUrl = IMAGE_URL+imgName;
					newCourseObj.setImageUrl(imgUrl);
				}
				else
				{
					newCourseObj.setImageUrl(oldCourseObj.getImageUrl());
				}
				
				courseService.updateCourseDetails(newCourseObj);
				
				redirectAttributes.addFlashAttribute("successMsg", "Course details updated successfully");
			}
			catch(Exception e)
			{
				redirectAttributes.addFlashAttribute("errorMsg", "Course details not updated due to some error");
				e.printStackTrace();
			}
			
			return "redirect:/courseManagement";
		}
		//---------------edit course ends-----------------------------
		
		@GetMapping("/deleteCourseDetails")
		public String deleteCourseDetails(@RequestParam("courseName") String courseName, RedirectAttributes redirectAttributes)
		{
			try
			{
				courseService.deleteCourseDetails(courseName);
				redirectAttributes.addFlashAttribute("successMsg", "Course deleted successfully");
			}
			catch(Exception e)
			{
				redirectAttributes.addFlashAttribute("errorMsg", "Course not deleted due to some error");
				e.printStackTrace();
			}
			return "redirect:/courseManagement";
		}
		
        //-----------------Feedback Start-----------------------------
		@Autowired
		private FeedbackService feedbackService;

	
		@GetMapping("/feedback")
		public String openFeedbackPage(Model model)
		{
		    List<Feedback> feedbackList = feedbackService.getAllFeedbacks();

		    model.addAttribute("feedbackList", feedbackList);

		    return "feedback";
		}
		
		
		@GetMapping("/editFeedback")
		public String editFeedback(@RequestParam Long id, Model model) {
		    Feedback feedback = feedbackService.getFeedbackById(id);
		    model.addAttribute("feedback", feedback);
		    return "edit-feedback";
		}

		@PostMapping("/updateFeedback")
		public String updateFeedback(@ModelAttribute Feedback feedback,
		                             RedirectAttributes redirectAttributes) {

		    feedbackService.saveFeedback(feedback);

		    redirectAttributes.addFlashAttribute("successMsg",
		            "Feedback updated successfully");

		    return "redirect:/feedback";
		}
		
		@GetMapping("/addFeedback")
		public String addFeedbackPage(Model model) {
		    model.addAttribute("feedback", new Feedback());
		    return "add-feedback";
		}
		
		@PostMapping("/saveFeedback")
		public String saveFeedback(@ModelAttribute Feedback feedback) {
		    feedbackService.saveFeedback(feedback);
		    return "redirect:/feedback";
		}
		@GetMapping("/deleteFeedback")
		public String deleteFeedback(@RequestParam Long id,
		                             RedirectAttributes redirectAttributes) {
		    feedbackService.deleteFeedback(id);
		    redirectAttributes.addFlashAttribute("successMsg",
		            "Feedback deleted successfully");
		    return "redirect:/feedback";
		}
		//------------Feedback End----------------------------------------------
		
		//------------Employee Mgt Start----------------------------------------
		
		@Autowired
		private EmployeeService employeeService;
		
		@GetMapping("/employee-management")
		public String employeeManagement(Model model)
		{
		    model.addAttribute("employeeList", employeeService.getAllEmployees());
		    return "employee-management";
		}
		
		@PostMapping("/save-employee")
		public String saveEmployee(@ModelAttribute Employee employee)
		{
		    employeeService.saveEmployee(employee);
		    return "redirect:/employee-management";
		}
		
		@GetMapping("/edit-employee/{id}")
		public String editEmployee(@PathVariable Long id, Model model)
		{
		    Employee employee = employeeService.getEmployee(id);
		    model.addAttribute("employee", employee);
		    return "edit-employee";
		}
		
		
		@PostMapping("/update-employee")
		public String updateEmployee(@ModelAttribute Employee employee)
		{
		    employeeService.saveEmployee(employee);
		    return "redirect:/employee-management";
		}
		
		@GetMapping("/add-employee")
		public String openAddEmployee(Model model) {
		    model.addAttribute("employee", new Employee());
		    return "add-employee";
		}
		
		@GetMapping("/delete-employee/{id}")
		public String deleteEmployee(@PathVariable Long id)
		{
		    employeeService.deleteEmployee(id);
		    return "redirect:/employee-management";
		}
		
		//-----------------Employee Mgt End---------------------------------------
		
		//-----------------Customer Mgt Start-------------------------------------
		
		@Autowired
		private CustomerService customerService;
		
		@GetMapping("/customer-management")
		public String customerManagement(Model model) {

		    model.addAttribute("customerList", customerService.getAllCustomers());

		    return "customer-management";
		}
		
		@GetMapping("/add-customer")
		public String addCustomer(Model model) {

		    model.addAttribute("customer", new Customer());

		    return "add-customer";
		}
		
		@PostMapping("/save-customer")
		public String saveCustomer(@ModelAttribute Customer customer) {

		    customerService.saveCustomer(customer);

		    return "redirect:/customer-management";
		}
		
		@GetMapping("/edit-customer/{id}")
		public String editCustomer(@PathVariable Long id, Model model) {

		    model.addAttribute("customer", customerService.getCustomer(id));

		    return "edit-customer";
		}
		
		@PostMapping("/update-customer")
		public String updateCustomer(@ModelAttribute Customer customer) {

		    customerService.saveCustomer(customer);

		    return "redirect:/customer-management";
		}
		
		@GetMapping("/delete-customer/{id}")
		public String deleteCustomer(@PathVariable Long id) {

		    customerService.deleteCustomer(id);

		    return "redirect:/customer-management";
		}
		
		@GetMapping("/customer-details/{id}")
		public String customerDetails(@PathVariable Long id, Model model) {

		    model.addAttribute("customer", customerService.getCustomer(id));

		    return "customer-details";
		}
		
		@GetMapping("/search-customer")
		public String searchCustomer(
		        @RequestParam(required = false) String keyword,
		        @RequestParam(required = false) String status,
		        @RequestParam(required = false) String sort,
		        Model model) {

		    List<Customer> customerList;

		    if (keyword != null && !keyword.isEmpty()) {
		        customerList = customerService.searchCustomer(keyword);
		    }
		    else if (status != null && !status.equals("All")) {
		        customerList = customerService.getCustomersByStatus(status);
		    }
		    else if ("new".equals(sort)) {
		        customerList = customerService.sortNewest();
		    }
		    else if ("old".equals(sort)) {
		        customerList = customerService.sortOldest();
		    }
		    else {
		        customerList = customerService.getAllCustomers();
		    }

		    model.addAttribute("customerList", customerList);

		    return "customer-management";
		}
		
		//-----------------Customer Mgt End---------------------------------------
       
	   //------------------Sales Start--------------------------------------------------
	    @Autowired
	    private SalesService salesService;

	    // Display All Sales
	    @GetMapping("/sales")
	    public String viewSales(Model model) {

	        model.addAttribute("salesList", salesService.getAllSales());

	        return "sales";
	    }

	    // Open Add Sale Page
	    @GetMapping("/add-sale")
	    public String addSale(Model model) {

	        model.addAttribute("sale", new Sales());

	        return "add-sale";
	    }

	    // Save Sale
	    @PostMapping("/saveSale")
	    public String saveSale(@ModelAttribute Sales sale) {

	        salesService.saveSale(sale);

	        return "redirect:/sales";
	    }

	    // Open Edit Page
	    @GetMapping("/edit-sale/{id}")
	    public String editSale(@PathVariable("id") Long saleId, Model model) {

	        model.addAttribute("sale", salesService.getSaleById(saleId));

	        return "edit-sale";
	    }

	    // Update Sale
	    @PostMapping("/update-sale")
	    public String updateSale(@ModelAttribute Sales sale) {
	        salesService.updateSale(sale);
	        return "redirect:/sales";
	    }
	    // Delete Sale
	    @GetMapping("/delete-sale/{id}")
	    public String deleteSale(@PathVariable("id") Long saleId) {

	        salesService.deleteSale(saleId);

	        return "redirect:/sales";
	    }
         // Search 
	    @GetMapping("/search-sale")
	    public String searchSale(@RequestParam String keyword, Model model) {

	        model.addAttribute("salesList",
	                salesService.searchCustomer(keyword));

	        return "sales";
	    }
	    
	    //Filter
	    @GetMapping("/filter-sale")
	    public String filterSale(@RequestParam String status, Model model) {

	        model.addAttribute("salesList", salesService.getByStatus(status));

	        return "sales";
	    }
	    
	    //Card
	    @GetMapping("/monthly-report")
	    public String monthlyReport(Model model) {

	        model.addAttribute("totalSales", salesService.getTotalSales());
	        model.addAttribute("totalRevenue", salesService.getTotalRevenue());
	        model.addAttribute("paidAmount", salesService.getPaidAmount());
	        model.addAttribute("pendingAmount", salesService.getPendingAmount());

	        model.addAttribute("report", salesService.getMonthlyReport());
	        model.addAttribute("courseRevenue", salesService.getCourseWiseRevenue());
	        model.addAttribute("paymentReport", salesService.getPaymentStatusReport());

	        return "monthly-report";
	    }	    
	  //-------------------Sales End----------------------------------------------------
}
