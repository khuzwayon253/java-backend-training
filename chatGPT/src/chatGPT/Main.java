package chatGPT;

public class Main {

	public static void main(String[] args) {
		
		UserService service = new UserService();
		
		User user1 = new User("Njabulo", "User442", true, "khuzwayon253@gmail.com");
		User user2 = new User("Someone", "User392", true, "someone@gmail.com");
		
		service.addUser(user1);
		service.addUser(user2);
		
		System.out.println(service.findByEmail("someone@gmail.com"));
		System.out.println(service);
		
		
	}

}
