package admin;

public class Admin {
	private String email, password, name;
	   
    public Admin(String email, String password, String name) {
        this.email = email;
        this.password = password;
        this.name = name;
    }
   
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getName() { return name; }
}
