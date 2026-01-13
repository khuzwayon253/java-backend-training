
package chatGPT;

public class User {
	String name;
	private String id;
	private boolean active;
	private String email;
	
	User(String name, String id,boolean active, String email){
		this.name = name;
		this.id = id;
		this.active = true;
		this.email = email;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public boolean isActive() {
		return active;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	private String validateEmail( String email) {
		if(email == null || !email.contains("@")){
			return "Invalid email";
		}else {
			return email;
		}
	}
	public String toString() {
		return name +"\n" + id + "\n" + email;
	}

}
