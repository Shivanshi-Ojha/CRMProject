package service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import entities.User;
import repository.UserRepository;
@Service
public class UserService {
	@Autowired
	private UserRepository userRepository;
	
	
	public void registerUser(User user) {
		
		userRepository.save(user);
		
	}
	
	public boolean loginUserService(String email, String password ) {
		
		User user = userRepository.findByEmail(email);
		if(user != null) {
		return password.equals(user.getPassword());
		}
		return false;
	}
	
	}
	
