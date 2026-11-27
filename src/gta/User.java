package gta;

import java.io.Serializable;

public class User implements Serializable {
	private static final long serialVersionUID = -8276237728370558497L;
	
	//Atribūti
	private String username, password;
	private static int counter = 0;
	private int id;
	
	public User() {}
	
	//Get metodes
	public String getUsername() {
		return username;
	}
	
	public String getPassword() {
		return password;
	}
	
	public int getId() {
		return id;
	}
	
	//Set metodes
	public void setUsername(String username) {
		this.username = username;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	
	public void setId() {
		id = counter++;
	}
	
	
}
