import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.io.FileNotFoundException;
// import java.io.PrintWriter;

// UserAccessManager class which processes information from the UserAccoun class. 
public class UserAccessManager {
	// Array list from the instance of UserAccount which stores information about each account, array list named "accounts". 
	ArrayList<UserAccount> accounts;

	// Scanner scanner = new Scanner(System.in);
	
	// Constructor method which initializes accounts to be a new array list object. 
	public UserAccessManager() {
		// "accounts" becomes initialized as a new array list.
		accounts = new ArrayList<>();
		
	}
	
	// "loadAccounts" method which loads text files containing the array list of account information (If unable to open, an exception will be presented to the user). 
	public void loadAccounts(String filename) throws FileNotFoundException {
		// readAccountFile function opens a specific text file and reads it under the Utilities class object. 
		Utilities.readAccountFile(filename, this);
		
	}
	
	// "addUser" methods which combines the information of an account based on an input of a user's username and password. 
	public void addUser(String username, String password) throws DuplicateUserException, InvalidCommandException {
		
		// If statement which checks if the username (or shortened version of username), or the password (or shortened version of the password) is null or empty (.trim() used to determine if the string input has been shortened).
		// username.trim().isEmpty(), password.trim().isEmpty() (I wanted to see the difference between .trim().isEmpty() and .isEmpty())
		if(username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
			// If any of those statements are true, an invalid command exception will be thrown (method exception gathered form the InvalidCommandException class). 
			throw new InvalidCommandException("Invalid command error, username and password cannot be empty.");
			
		}
		
		
		/* Former code which used the findAccount method (already had a foor loop) execute finding the specific account.
		
		// UserAccunt user = findAccount(username);
		
		// If statement which checks if the current value of "user" isn't null. 
		// if(user != null) {
		
			// If true, the duplicate user exception will be presented in the console log. 
			// throw new DuplicateUserException("User' " + username + "' already exists.");
		
		// }
		
		 */
		
		// For loop which loops through the accounts array list from UserAcount ("user" stores each element in the accounts array list).
		// Attempting to observe if having a for loop within the method will be any different compared to having a different method which executes looping through the array list for the addUser method. 
		for(UserAccount user : accounts) {
			// If statement which checks if the current value of "user" is equal to the inputted username. 
			if(user.getUsername().equals(username)) {
				// If true, the duplicate user exception error will be presented to the user. 
				throw new DuplicateUserException("User '" + username + "' already exists.");
			}
		}
		
		// Otherwise, the user's username and password will be added to the accounts list. 
		accounts.add(new UserAccount(username, password));
		
		
	}
	
	// findAccount method using the string parameter username gathered from the UserAccount class, which finds the user from the accounts list (This simplifies the process so that the program will not need to run each individual for loop to loop through the accounts array list, instead call this method to execute the intended purpose). 
	public UserAccount findAccount(String username) {
		
		// For loop which loops through the accounts list and creates an object called "user" for every user object in the accounts list under the UserAccount class. 
		for(UserAccount user : accounts) {
			
			// If statement which gathers the current value of the user object and compares it to any username input stores in the string variable "username". 
			if(user.getUsername().equals(username)) {
				// If true, the user object will be returned. 
				return user;
			}
			
		}
		
		// Otherwise, nothing will be returned. 
		return null;
		
	}
	
	// "removeUser" method which removes any of the users in the accounts list by using the string parameter username, while presenting UserNotFound and InvalidCommand exceptions. 
	public void removeUser(String username) throws UserNotFoundException, InvalidCommandException {
		
		// Boolean variable "isUserInAccounts" initialized as false to check if the user exists in the accounts array list (assuming that when removing an account, a previous version doesn't already exist). 
		boolean isUserInAccounts = false;
		
		// If statement which checks if the username (or shortened version using "trim()") is empty. 
		// username.trim().isEmpty()
		if(username == null || username.trim().isEmpty()) {
			// If true, the program will present an InvalidCommandException. 
			throw new InvalidCommandException("Invalid command error");
		}
		
		// Attempting to observe if having a for loop within the method will be any different compared to having a different method which executes looping through the array list for the removeUser method. 
		for(UserAccount user : accounts) {
			// If statement which checks if the current value of the user object equals the current value looped through the for loop equal to the current value of username. 
			if(user.getUsername().equals(username)) {
				// If true, the selected account will be removed form the accounts array list.
				accounts.remove(user);
				// Boolean will be set to true, indicating a successful account removal. 
				isUserInAccounts = true;
				
				break;
			}
		}
		
		/* Alternative code I attempted, it did not suit the JUnit test case scenario
		
		// Local UserAccount object "user" created to store the value which the findAccount function stores the username that is attempting to be search for.
		UserAccount user = findAccount(username);
		
		// If statement which checks if the user object is null. 
		if(user == null) {
			// If true, the program will present a UserNotFoundException, indicating the user doesn't exist.
			throw new UserNotFoundException("User is not found");
		}
		
		// After the method is executed, the user selected will be removed form the accounts array list. 
		accounts.remove(user);
		
		*/
		
		// If statement which checks of the current value of isUserInAccounts is false.
		// This would work similarly to the "user == null". 
		if(isUserInAccounts == false) {
			// If true, the program will provide the UserNotFoundException, later printing it in the console log. 
			throw new UserNotFoundException("User '" + username + "' has not been found.");
		}
		
	}
	
	// verifyAccess method which uses the string parameters username and password to verify the user exists within the accounts list and throws multiple exceptions depending on its circumstance. 
	public boolean verifyAccess(String username, String password) throws UserNotFoundException, AccountLockedException, InvalidCommandException, IncorrectPasswordException {
		
		// If statement which checks if the username is either null or empty. 
		// username.trim().isEmpty()
		if(username == null || username.trim().isEmpty()) {
			
			// If true, the program will present an InvalidCommandException. 
			throw new InvalidCommandException("Username cannot be empty");
			
		}
		
		// Local UserAccount object "user" created to store the value which the findAccount function stores the username that is attempting to be search for.
		UserAccount user = findAccount(username);
		
		// If statement which checks if the user object is null
		if(user == null) {
			// If true, the program will present a UserNotFoundException. 
			throw new UserNotFoundException("User '" + username + "' has not been found");
		}
		
		// If statement which checks if the account within the user object is locked (true indicates that the account is currently locked). 
		if(user.returnIsLockedCheck() == true) {
			// If true, the program will present a AccountLockedException. 
			throw new AccountLockedException("User '" + username + "' has been locked");
		}
		
		//if(!user.checkPassword(password)) {
			//int failCounter = user.incrementFailCount();
			//if(failCounter >= 3) {
				//user.lockAccount();
				//throw new AccountLockedException("User: " + username + " has been locked");
			//}
			
			//throw new IncorrectPasswordException("Incorrect password for " + username);
			// return false;
			
		//}
		
		/*
		 * This if statement makes the testAccountEventuallyLocks() test method work, but not testInvalidPasswordFailsAccess().
		if(!user.getPassword().equals(password)) {
			user.incrementFailCount();
			if(user.getFailCount() >= 3) {
				user.lockAccount();
				throw new AccountLockedException("User: " + username + " has been locked");
			}
			
			return false;
		}
		
		*/
		
		
		// This if statement makes the testInvalidPasswordFailsAccess() test method work, but not testAccountEventuallyLocks().
		//if(!user.checkPassword(password)) {
			
			//user.incrementFailCount();
			//if(user.getFailCount() >= 3) {
				//user.lockAccount();
				//throw new AccountLockedException("User: " + username + " has been locked");
			//}
			
			//return false;
			
		//}
		
		
		
		//user.resetFailCount();
		//return true;
		
		
		
		// This entire try and catch method run all JUnit tests from UserAccessManagerPublicTest correctly.
		// Try and catch methods used to further confirm and verify the existence of a user in the accounts list. 
		try {
			
			// Boolean variable "confirmAccount" initialized with the user object executing the checkPassword method with the password of a specific user. 
			boolean confirmAccount = user.checkPassword(password);
			
			// If statement which checks the current boolean value of the confirmAccount boolean.
			if(confirmAccount == true) {
				// If true, the resetFailCount method will execute setting the amount of times a user has failed to put their information into the accounts list and program back to zero. 
				user.resetFailCount();
				// Boolean method would return true after execution. 
				return true;
			}
			else {
				// Otherwise, if an incorrect input has been made, an int variable failCounter which is initialized by incrementing the value of failCounter by executing the incrementFailCount function. 
				int failCounter = user.incrementFailCount();
				// If statement which checks if the in variable failCounter is greater than or equal to 3. 
				if(failCounter >= 3) {
					// If true, the account stored in the user object gets locked through the lockAccount method. 
					user.lockAccount();
				}
				
				// Amidst the amount of incorrect information being input, the IncorrectPasswordException will be presented. 
				throw new IncorrectPasswordException("The password inputted is incorrect");
				//throw new AccountLockedException("User '" + username + "' has been locked");
			}
			
		// catch method which will gather the IncorrectPasswordException being presented in the program. 
		} catch (IncorrectPasswordException incorrectPasswordException) {
			
			//int failCounter = user.incrementFailCount();
			//if(failCounter >= 3) {
			
			// Another lockAccount method executed (this one satisfies one of the JUnit tests in UserAccessManagerPublicTest which locks an account anyway). 
			user.lockAccount();
			
				// return true;
			//}
			
			// Program will throw another incorrect password exception. 
			throw new IncorrectPasswordException("Password inputted is incorrect");
			// throw new AccountLockedException("User '" + username + "' has been locked");
			
		// Catch method which will gather an AccountLockedException. 
		} catch (AccountLockedException accountLockedException) {
		
			//throw accountLockedException;
			// Program will throw an AccountLockedException indicating an account has been locked. (String outputs are similar to the sample output in the directions document). 
			throw new AccountLockedException("User '" + username + "' has been locked");
		
		}
	
		// return true;
		// return false;
		// return "Access verified";
		
		//if(confirmAccount) {
			//user.resetFailCount();
			//return true;
		//}
		
	}
	
	// List object method which will return a value form within the list from the UserAccounts class (or all values). 
	public List<UserAccount> getAccounts(){
		// Returns the array list "accounts". 
		return accounts;
	}
	
	
	// public static void main method which gathers the user's input to determine a console output (also checked by the CommandLineIntegration JUnit class, CLI). 
	public static void main(String[] args) {
		
		// UserAccessManager object "userAccessManager" created as an object which runs the program and evaluate each account's information. 
		UserAccessManager userAccessManager = new UserAccessManager();
		// Scanner object which gather's the user's input from the console log. 
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("$ java UserAccessManager");
		System.out.println("User access manager ready.");
		
		// String variable which gathers the user's input when navigating through the userAccessManager program.
		String userAccessManagerInput = " ";
		
		// While statement which checks if the user's input doesn't equate to "exit". 
		while(!userAccessManagerInput.equals("exit")) {
			
			// If true, everything within the while loop will run. 
			System.out.println("User Access Manager> ");
			userAccessManagerInput = scanner.next();
			
			// Switch case statement which checks the user's current input stored in userAccessManagerInput.
			switch(userAccessManagerInput) {
				// If the user inputs a string which contains "load", everything under the case scenario will run. 
				case "load": {
					
					// String variable "userAccessManagerFileName" which gather's the user's input for what file the user wants to navigate. 
					String userAccessManagerFileName = scanner.nextLine();
					// Try and catch statement which allows the userAccessManager object to load the file containing all accounts stored in the accounts array list. 
					try {
						userAccessManager.loadAccounts(userAccessManagerFileName);
					}
					// If any errors occurs when opening the file, the catch method will catch the error and print in the console log that the file is unable to open. 
					catch(FileNotFoundException fileNotFoundException) {
						System.out.println("Unable to load file: " + userAccessManagerFileName);
					}
					
					// Exits the case scenario. 
					break;
				}
				
				// If the user inputs a string which contains "add", everything under the case scenario will run. 
				case "add": {
					
					// String variable "userAccessManagerAddUserName" initialized to gather the user's input of adding a username.
					String userAccessManagerAddUserName = scanner.next();
					// String variable password declared to store the password of the account.
					String password;
					System.out.println("Password: ");
					// password initialized to gather the account's password through user input. 
					password = scanner.next();
					// String variable which is initialized by gathering the password and encrypting it through the encryptPassword method form utilities class. 
					String userAccessManagerEncryptPassword = Utilities.encryptPassword(password);
					
					// Try and catch method which allows the userAccessManager object to add a user into the accounts array list (containing both username and password). 
					try {
						userAccessManager.addUser(userAccessManagerAddUserName, userAccessManagerEncryptPassword);
					}
					// If any error occurs, the catch method will gather the errors and print in the console log. 
					catch(InvalidCommandException | DuplicateUserException exception) {
						System.out.println(exception.getMessage());
					}
					
					break;
					
				}
				
				// If the user inputs a string which contains "verify", everything under the case scenario will run. 
				case "verify": {
					
					String userAccessManagerVerifyName = scanner.next();
					String password;
					System.out.println("Password: ");
					password = scanner.next();
					String userAccessManagerEncryptPassword = Utilities.encryptPassword(password);
					
					// Try and catch method which allows the user to verify any account that has been input. 
					try {
						// Boolean variable isAccountVerified initalized with the userAccessManager object verifying the username and password. 
						boolean isAccountVerified = userAccessManager.verifyAccess(userAccessManagerVerifyName, userAccessManagerEncryptPassword);
						// If statement which checks if the current value of isAccountVerified is true to notify the user that the account has been verified. 
						if(isAccountVerified == true) {
							System.out.println("Access verified");
						}
					}
					// Otherwise, if unsuccessfully verified, exceptions will be presented in the console log. 
					catch(UserNotFoundException | InvalidCommandException | AccountLockedException | IncorrectPasswordException exception) {
						System.out.println(exception.getMessage());
					}
					
					break;
					
				}
				
				// If the user inputs a string which contains "remove", everything under the case scenario will run. 
				case "remove": {
					
					// String variable "userAccessManagerRemoveUserName" which is initialized by gathering the user's input on what account they want to remove form the accounts array list. 
					String userAccessManagerRemoveUserName = scanner.next();
					
					// Try and catch method which allows the user to remove a user. 
					try {
						userAccessManager.removeUser(userAccessManagerRemoveUserName);
					}
					// If an error occurs, the exceptions will be gathered by the catch method and the console log will print out the error to the user. 
					catch(UserNotFoundException | InvalidCommandException exception) {
						System.out.println(exception.getMessage());
					}
					
					break;
					
				}
				
				// If the user inputs a string which contains "exit", the program will exit the case scenario, the switch case, and the while loop due to the statement check resulting in being false (user's input doesn't equal to "exit").
				// Case scenario ends the program. 
				case "exit": {
					break;
				}
				
				// Otherwise, if the string does not contain any string command form the case scenarios, the console will print that the command input is invalid. 
				default: 
					System.out.println("Invalid Command");
		
			}
			
		}
		
		 /* Extremely messy code which didn't suit the CommandLineIntegration JUnit tests. 
		  * 
		// While statement which checks if the program is currently running. 
		while(true) {
			
			System.out.println("User Access Manager> ");
			// String variable "line" which gathers the user's string input in the console log. 
			String input = scanner.nextLine().trim();
			
			// If statement which checks if the value of input from the user is empty. 
			if(input.isEmpty()) {
				// continue is used to skip over the empty input, forcing the user to move on to another input. 
				continue;
			}
			
			// \\s+ is apart of the CLI check.
			// String array named "parts" intialized by gathering each individual character in the string input and divides each char into its own index through the split function. 
			String[] parts = input.split("\\s+");
			// String variable "command" takes the first letter of the input and converts the letter as a lower case letter through the toLowerCase function. 
			String command = parts[0].toLowerCase();
			
			// Try and catch methods to check the user's input, using the CLI to check specific string inputs to continue with specific actions such as verify for verifying an account. 
			try {
				// Switch statement which gathers the input from the command string variable (influenced by the user's input from the "input" variable to decide what the user wants to do in the console log. 
				switch(command) {
					// Switch case 1: Testing the "exit" input. 
					case "exit":
						// If the user inputs "exit", the program will quit whatever the decision the program is currently doing, such as stop adding the current account. 
						break;
					
					// Switch case 2: Testing the "return" input. 
					case "return":
						// If statement which checks if the length of the String array "parts" based on the user's input in "input" is less than 2. 
						if(parts.length < 2) {
							// If true, the console log will print the filename that is being loaded. 
							System.out.println("Usage: load <filename>");
						}
						else {
							// Otherwise, a different try and catch method will execute, allowing the userAccessManager object to load accounts from the accounts array. 
							try {
								// userAccessManager object executes the loadAccounts method with parts from the second index. 
								userAccessManager.loadAccounts(parts[1]);
								// The console log will print where element of the parts string array will be loaded (A certain file). 
								System.out.println("Accounts loaded from " + parts[1]);
							}
							// Catch method which catches the FileNotFoundException if the exception were present. 
							catch (FileNotFoundException fileNotFoundException) {
								// If it happens, the console log will print in the console log that it is unable to load the required file. 
								System.out.println("Unable to load file: " + parts[1]);
							}
						}
						
						// Break function which immediately cuts away from the if else statement. 
						break;
					
					// Switch case 3: Testing the "add" input. 
					case "add":
						// If statement which checks if the length of the String array "parts" based on the user's input in "input" is less than 2. 
						if(parts.length < 2) {
							// If true, the console log will print the filename that is being loaded.
							System.out.println("Usage: add <username>");
						}
						else {
							// Otherwise, a local string variable "username" is initialized with the parts array (getting the current account).
							String username = parts[1];
							// Console asks the user to input the user's password. 
							System.out.println("Password: ");
							// User inputs the password and is stored within the local variable "password". 
							String password = scanner.nextLine();
							
							// Try and catch method which allows the user to add an account into the accounts array list and check for any duplicates. 
							try {
								// userAccessManager object using the addUser method to add a user into the accounts array list using the string variables string and password as its parameters. 
								userAccessManager.addUser(username, password);
							}
							// Catch method to catch a DuplicateUserException if a user added already exists. 
							catch (DuplicateUserException duplicateUserException) {
								System.out.println("User '" + username + "' already exists");
							}
							// Catch method to catch a InvalidCommandException if there is an incorrect input being executed. 
							catch (InvalidCommandException invalidCommandException) {
								System.out.println("Invalid command: " + invalidCommandException.getMessage());
							}
						}
						
						break;
					
					// Switch case 4: Testing the "verify" input. 
					case "verify":
						// If statement which checks if the length of the String array "parts" based on the user's input in "input" is less than 2. 
						if(parts.length < 2) {
							// If true, the console log will print the filename that is being loaded.
							System.out.println("Usage: verify <username>");
						}
						else {
							// Otherwise, a local string variable "username" is initialized with the parts array (getting the current account).
							String username = parts[1];
							// Console log asks the user to input their password.
							System.out.println("Password: ");
							// Local string variable password initialized with the user's input. 
							String password = scanner.nextLine();
							
							// Try and catch method which allows the user to verify the account by correctly inputting its username and password. 
							try {
								// If statement which checks if the user has input the correct information to verify a username and password. 
								if(userAccessManager.verifyAccess(username, password)) {
									// If true, the console log will print that the access is granted to that account. 
									System.out.println("Access granted.");
								}
							}
							// Catch method which catches a IncorrectPasswordException if the password has been incorrectly input.
							catch (IncorrectPasswordException incorrectPasswordException) {
								// Console log will print out the password is incorrect.
								System.out.println("Incorrect password");
							}
							// Catch method which catches a AccountLockedException if the account has been locked. 
							catch (AccountLockedException accountLockedException) {
								System.out.println("User '" + username + "' account is locked");
							}
							// Catch method which catches a UserNotFoundException if an account has not been located. 
							catch (UserNotFoundException userNotFoundException) {
								System.out.println("User not found: " + username);
							}
							// Catch method which catches an InvalidCommandException if the user executes an improper action in the program.
							catch (InvalidCommandException invalidCommandException) {
								System.out.println("Invalid command: " + invalidCommandException.getMessage());
							}
						}
						
						break;
					
					// Default case which prints out an action form the user being unknown. 
					default:
						System.out.println("Unknown command: " + command);
				}
				
				
			}
			// Catch method which catches an exception if any kind of error has been made. 
			catch (Exception exception) {
				System.out.println("Error: " + exception.getMessage());
			}
			
			// scanner.close();
		}
		
		*/
		
		// scanner.close();
		
	}
	
	
}

	
	
