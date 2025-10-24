Feature: login
	Description:you can login if the username and password is true
	
	

	
	
	
Scenario: login
	Given the username is "Hadeel"
	And the password is "Ha123"
	Then login is done 
	And welcome 
	
Scenario:  Wrong login wrong pass
	Given the username is "Hadeel"
	And the password is "Ha133"
	Then login failed 
	And sorry
	
	Scenario:  Wrong login wrong usernam
	Given the username is "HadeelDara"
	And the password is "Ha123"
	Then login failed 
	And sorry
	
	Scenario:  Wrong login wrong usernam and wrong pass
	Given the username is "HadeelDara"
	And the password is "Ha133"
	Then login failed 
	And sorry	

