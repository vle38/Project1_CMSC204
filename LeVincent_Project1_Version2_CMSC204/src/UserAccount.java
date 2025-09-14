
// UserAccount class which contains the information of a user being input. 
public class UserAccount {

	// String variable "username" declared to contain the user's name. 
	String username;
	// String variable "password" declared to contain the user's password. 
	String password;
	// Int variable "failCount" declared to maintain the number of times the user has input the incorrect information. 
	int failCount;
	// Boolean variable "lockedCheck" declared whether to lock a user out of their account (True = locked, false = not locked). 
	boolean lockedCheck;
	
	// Constructor method UserAccount which initializes specific objects to contain an account's information. 
	public UserAccount(String username, String password) {
		
		// "this.username" initialized as the current username into the current object instance. 
		this.username = username;
		// "this.password" initialized as the current password into the current object instance (the current user's password). 
		this.password = password;
		// "this.failCount" initialized as the current amount of fails the user has put in their account information. 
		this.failCount = 0;
		// "this.lockedCheck" initialized as the current status of the account, whether or not the account is locked.  
		this.lockedCheck = false;
		
	}
	
	// String method "getUsername" declared to return the username of the user. 
	public String getUsername() {
		// When executed, the method will return the user's username. 
		return username;
		
	}
	
	// String method "getPassword" declared to return the user's password.
	public String getPassword() {
		// When executed, the method will return the password. 
		return password;
		
	}
	
	// Int method "incrementFailCount" declared to return the number of times a user has input the incorrect information of their account.
	public int incrementFailCount() {
		// When executed, the value of "failCount" will be incremented by one.
		failCount++;
		// Once incremented, the current value of "failCount" will be returned to the user. 
		return failCount;
		
	}
	
	// int method "getFailCount" declared to return the total times the user has input the wrong account information.
	public int getFailCount() {
		// When executed, the current value of "failCount" is returned. 
		return failCount;
		
	}
	
	// "resetFailCount" method declared to set the value of failCount to zero, indicating no more failures.
	public void resetFailCount() {
		// When executed, the new value of failCount will be set to zero. 
		failCount = 0;
		
	}
	
	// "lockAccount" method declared to set the boolean value of "lockedCheck" to true.
	public void lockAccount() {
		// When executed, "lockedCheck" is now assigned to be true.
		lockedCheck = true;
		
	}
	
	// Boolean method "returnIsLockedCheck" declared to return the current value of "lockedCheck". 
	public boolean returnIsLockedCheck() {
		// When executed, the value of lockedCheck will be returned to the user, either true or false. 
		return lockedCheck;
		
	}
	
	
	
	// Boolean method "checkPassword" declared to check the password that has been inputted by the user, if any mistakes are made, AccountLockedException and IncorrectPasswordException will be presented.
	public boolean checkPassword(String passwordInput) throws AccountLockedException, IncorrectPasswordException {
		
		// If statement that checks if "returnIsLockedCheck" equal to true (if the variable lockedCheck is set to true).
		if(returnIsLockedCheck() == true) {
			// If true, AccountLockException will be presented to the user.
			throw new AccountLockedException("User '" + username + "' is locked.");
			
		}
		// If statement which checks if the password parameter "passwordInput" is null or not equal to the password of a specific account object.
		if(passwordInput == null || !passwordInput.equals(this.password)) {
			// If either statement of the if statement is true, IncorrectPasswordException will be presented to the user.
			throw new IncorrectPasswordException("Incorrect password");
			
		}
		// Due to being a boolean method, returning true satisfies the demand of the method type.
		return true;
		
	}
	
	// Method requires an override.
	// toString method which returns the username.
	@Override
	public String toString() {
		
		return username;
		
	}
	
	// Method requires an override.
	// Boolean method equals with an object parameter to check if each object from the UserAccount array list are equal to the current object. 
	@Override
	public boolean equals(Object object) {
		// If statement that checks the current object
		if(this == object) {
			// If true, the boolean method will return true. 
			return true;
			
		}
		// If statement which checks if the current object is an instance of UserAccount
		if(!(object instanceof UserAccount)) {
			// If the statement is true (object isn't an instance of UserAccount), the boolean method will return false.
			return false;
			
		}
		
		// UserAccount object initialized to store the current object containing an account's information.
		UserAccount anotherUser = (UserAccount) object;
		
		// Boolean method will return specific object's username and equal to another object's username. 
		return this.username != null && this.username.equals(anotherUser.username);
		
	}
	
	
	
	
	
	
	
	
	
}
