// ----------------------------------------------------------------------
// COMP 249 ASSIGNMENT 1 
// Written by: Ryan Medlej (40199472) && Roman Stikhin (40292040)
// ----------------------------------------------------------------------
package Vehicles;

public class Vehicle {

	// Initialize variables
	protected String make;
	protected String model;
	protected int year;
    protected String plateNumber; 

    // Default constructor
	public Vehicle() {
		this.make = "N/A";
		this.model = "N/A";
		this.year = 0;
	}

	// Parameterized constructor
	public Vehicle(String make, String model, int year) {
		this.make = make;
		this.model = model;
		this.year = year;
	}

	// Copy constructor
	public Vehicle(Vehicle other) {
		this.make = other.make;
		this.model = other.model;
		this.year = other.year;
	}

	// Getters
	public String getMake() {
		return make;
	}
	
	public String getModel() {
		return model;
	}
	
	public int getYear() {
		return year;
	}
	public String getPlateNumber() {
	        return plateNumber; 
	    }
	
	// Setters
	public void setMake(String make) {
		this.make = make;
	}

	
	public void setModel(String model) {
		this.model = model;
	}

	public void setYear(int year) {
		this.year = year;
	}
	
	// The equals method (the new and improved way)
	@Override
	public boolean equals(Object otherObject) {
	   
	    if (otherObject == null) {
	        return false;
	    }

	    if (this.getClass() != otherObject.getClass()) {
	        return false;
	    }
	
	    Vehicle otherVehicle = (Vehicle) otherObject;

	    return ((this.make.equals(otherVehicle.make)&&this.model.equals(otherVehicle.model))&&this.year==otherVehicle.year);
	}

	// toString (that is going to be overridden)
	@Override
	public String toString() {
		return "\nThe maker is: "+this.make +"\nThe model is: "+ this.model+"\nThe year is: "+this.year;
	}
}
