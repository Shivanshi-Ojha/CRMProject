package entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Pattern;

@Entity
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column
	@Pattern(regexp="^[a-z,A-Z]{5,25}$", message="Invalid name Format")
	private String name;
	
	@Column
	@Pattern(
		    regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$",
		    message = "Enter a valid email address"
      )
	private String email;
	
	@Column
	@Pattern(
	    regexp = "^[a-zA-Z0-9]+$",
	    message = "Password can contain only letters and numbers"
	)
	private String password;
	
	@Column
	@Pattern(
	    regexp = "^[6-9]\\d{9}$",
	    message = "Enter a valid 10-digit mobile number"
   )
	private String phoneno;
	
	
	@Column
	@Pattern(
	    regexp = "^[A-Za-z ]{2,30}$",
	    message = "Enter a valid city name"
	)
	private String city;
	
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getPhoneno() {
		return phoneno;
	}

	public void setPhoneno(String phoneno) {
		this.phoneno = phoneno;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}
	
	
}
