// ----------------------------------------------------------------------
// COMP 249 ASSIGNMENT 1 
// Written by: Ryan Medlej (40199472) && Roman Stikhin (40292040)
// ----------------------------------------------------------------------
package Vehicles;

public class Truck extends Vehicle {
	
	protected double maxCapacity;
	
	// Default constructor
	public Truck () {
		super();
		maxCapacity = 0;
	}

	// Parameterized constructor
	public Truck(String make, String model, int year, double maxCapacity) {
		super(make, model, year);
		this.maxCapacity = maxCapacity;
	}

	// Copy Constructor
	public Truck(Truck other) {
		super(other);
		this.maxCapacity = other.maxCapacity;
		this.plateNumber = other.plateNumber;
	}
	
	
	// Getters 
	public double getMaxCapacity() {
		return maxCapacity;
	}

	// Setters
	public void setMaxCapacity(double maxCapacity) {
		this.maxCapacity = maxCapacity;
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
	
		Truck otherTruck = (Truck) otherObject;

		return super.equals(otherTruck) && Math.abs(this.maxCapacity - otherTruck.maxCapacity) <0.0000001;
	}
	// Override the toString method
	@Override
	public String toString() {
		return super.toString() + "\nThe maximum capacity is: " + maxCapacity + " kg";
	}
}
