package chatGPT;

import java.util.ArrayList;
import java.util.List;

public class UserService {
	private final List<User> users = new ArrayList<>();
	
	public void addUser(User user) {
		if(user == null) {
			throw new IllegalArgumentException("User cannot be null");
		}
		if(emailExist(user.getEmail())) {
			throw new IllegalArgumentException("Email already exist");
		}
		users.add(user);
	}
	
	
	
	private boolean emailExist(String email) {
		for(User user : users) {
			if(user.getEmail().equalsIgnoreCase(email)) {
				return true;
			}
		}
		return false;
	}
	
	public void removeUser(String userId) {
		boolean removed = false;
		for(User user : users) {
			if(user.getId().equals(userId)) {
				 removed = true;
			}
			
		}
		if(!removed) {
			throw new IllegalArgumentException("Email not found");
		}
	}
	
	public User findByEmail(String email) {
		if(email == null) {
			throw new IllegalArgumentException("Email not found");
		}
		
		for(User user : users) {
			if( user.getEmail().equalsIgnoreCase(email)) {
				return user;
			}
		}
		throw new IllegalArgumentException("User not found");
		
	}

}
