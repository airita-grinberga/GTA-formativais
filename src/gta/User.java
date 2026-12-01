package gta;

import java.io.Serializable;

public class User implements Serializable {
	private static final long serialVersionUID = -8276237728370558497L;
	
	//Atribūti
	private String username, password;
	private int id;

	// Katram lietotājam savi varoņi (tiek serializēti kopā ar User)
	private Franklins franklins;
	private Maikls maikls;
	private Trevors trevors;
	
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
	
	public void setId(int id) {
		this.id = id;
	}

	// Varoņi (izveidojas pirmajā pieprasījumā, tāpēc vecie lietotāji no users.ser arī strādā)
	public Franklins getFranklins() {
		if (franklins == null) franklins = new Franklins();
		return franklins;
	}

	public Maikls getMaikls() {
		if (maikls == null) maikls = new Maikls();
		return maikls;
	}

	public Trevors getTrevors() {
		if (trevors == null) trevors = new Trevors();
		return trevors;
	}
}