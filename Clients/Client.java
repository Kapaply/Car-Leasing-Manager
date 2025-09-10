// ----------------------------------------------------------------------
// COMP 249 ASSIGNMENT 1 
// Written by: Ryan Medlej (40199472) && Roman Stikhin (40292040)
// ----------------------------------------------------------------------
package Clients;

public class Client {
	
	// Initialize the attributes
	
	private String clientID;
	private String name;
	private long phoneNumber;
	private String email;

	// Parameterized constructor
	public Client(String clientID, String name, long phoneNumber, String email) {

		this.clientID = clientID;
		this.name = name;
		this.phoneNumber = phoneNumber;
		this.email = email;

	}

	// Default constructor
	public Client() {
		this.name = "N/A";
		this.phoneNumber = 0;
		this.email = "N/A";
	}

	// Copy constructor
	public Client(Client other) {

		this.name = other.name;
		this.phoneNumber = other.phoneNumber;
		this.email = other.email;

	}

	// Getters
	public String getClientID() {
		return this.clientID;
	}
	public String getName() {
		return this.name;
	}

	public long getNumber() {
		return this.phoneNumber;
	}

	public String getEmail() {
		return this.email;
	}
	
	// Setters
	public void setClientID(String clientID) {
		this.clientID = clientID;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setPhoneNumber(long number) {
		this.phoneNumber = number;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
    // New equal method
    public boolean equals(Object otherObject) {
 	   
	    if (otherObject == null) {
	        return false;
	    }

	    if (this.getClass() != otherObject.getClass()) {
	        return false;
	    }
	
	    Client otherClient = (Client) otherObject;

	    return ((this.clientID.equals(otherClient.clientID)&&this.name.equals(otherClient.name))&&this.phoneNumber==otherClient.phoneNumber&&this.email.equals(otherClient.email));
	}
    
    // print out the information
    public String toString() {
    	return "Client ID: " + this.clientID +"\nClient name: "+this.name+"\nClient phone number: "+ this.phoneNumber + "\nClient email: "+this.email;
    }

}
