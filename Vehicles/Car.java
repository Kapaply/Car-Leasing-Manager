// ----------------------------------------------------------------------
// COMP 249 ASSIGNMENT 1 
// Written by: Ryan Medlej (40199472) && Roman Stikhin (40292040)
// ----------------------------------------------------------------------
package Vehicles;

public class Car extends Vehicle{
	
	// Initialize each variable
	protected int maxPassengers;

	// Default constructor
	public Car() {
		super();
		this.maxPassengers = 0;
	}

	// Parameterized constructor
	public Car(String make, String model, int year, int maxPassengers) {
		super(make, model, year);
		this.maxPassengers = maxPassengers;
	}

	// Copy constructor
	public Car(Car other) { 
		super(other);
		this.maxPassengers = other.maxPassengers;
	}

	// Getters
	public int getMaxPassengers() {
		return maxPassengers;
	}

	// Setters
	public void setMaxPassengers(int numDoors) {
		this.maxPassengers = numDoors;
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

	    Car otherCar = (Car) otherObject;

	    return super.equals(otherCar) && this.maxPassengers == otherCar.maxPassengers;
	}

	// Override the toString method
	@Override
	public String toString() {
		return super.toString() + "\nThe max passengers is: " + maxPassengers;
	}
}

