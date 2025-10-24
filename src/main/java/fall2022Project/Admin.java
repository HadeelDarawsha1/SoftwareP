package fall2022Project;

import fall2022Project.User;

public class Admin extends User {
	
	protected String name;
	protected String password;
	protected boolean isLogged;
		
	public Admin(String name,String password)
	{
		this.name = name;
		this.password = password;
		this.isLogged = false;
	}
	
	public boolean login(String username,String password)
	{
		this.isLogged = this.password.equals(password);
		return this.isLogged;
	}
	

	public boolean logout()
	{
		this.isLogged = false;
		return this.isLogged;
	}
	
	public boolean isLogged()
	{
		return this.isLogged;
	}
}
