// ----------------------------------------------------------------------
// COMP 249 ASSIGNMENT 1 
// Written by: Ryan Medlej (40199472) && Roman Stikhin (40292040)
// ----------------------------------------------------------------------
package Clients;

import Vehicles.Vehicle;

public class LeaseRecord {
	
	// Initialize the variables
    private Client client;
    private Vehicle vehicle;
    
    // Parameterized constructor
    public LeaseRecord(Client client, Vehicle vehicle) {
        this.client = client;
        this.vehicle = vehicle;
    }
    
    // Getters
    public Client getClient() {
        return client;
    }
    
    // Setters
    public Vehicle getVehicle() {
        return vehicle;
    }
    
    // print out the information
    @Override
    public String toString() {
        return "Client " + client.getClientID() + " leased Vehicle " + vehicle.getPlateNumber();
    }
    
}
