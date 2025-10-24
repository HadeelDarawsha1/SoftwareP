 package fall2022Project;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import static org.junit.Assert.assertEquals;

import fall2022Project.Admin;


public class AdminLoginSteps {
	
	Admin admin;
	String username;
	String password;
	
	public AdminLoginSteps()
	{
		admin = new Admin("amnaOth","am123");
	}
	

	@Given("the username is {string}")
	public void the_username_is(String string) {
	    // Write code here that turns the phrase above into concrete actions
		this.username="amnaOth";
	  
	}

	@Given("the password is {string}")
	public void the_password_is(String string) {
	    // Write code here that turns the phrase above into concrete actions
		this.password="am123";
	 
	}

	@Then("login is done")
	public void login_is_done() {
	    // Write code here that turns the phrase above into concrete actions
		assertEquals( admin.login(username, password),true);
	    
	}

	@Then("welcome")
	public void welcome() {
		assertEquals( admin.isLogged() , true );
	   
	}

	@Then("login failed")
	public void login_failed() {
	    // Write code here that turns the phrase above into concrete actions
		this.username="amnaOth234";
		this.password = "am133jh";
		assertEquals( admin.login(username, password) , false );
	    
	}

	@Then("sorry")
	public void sorry() {
	    // Write code here that turns the phrase above into concrete actions
		assertEquals( admin.isLogged() , false );
	   
	}


	
}
