// ----------------------------------------------------------------------
// COMP 249 ASSIGNMENT 1 
// Written by: Ryan Medlej (40199472) && Roman Stikhin (40292040)
// ----------------------------------------------------------------------
package Vehicles;

public class ElectricTrucks extends Truck {

	private static int counter = 1001;
	private String plateNumber;
	private double autonomyRange;
	
	// Default constructor
	public ElectricTrucks() {
		super();
		this.plateNumber = "N/A";
		this.autonomyRange = 0.0;
	}

	// Parameterized constructor
	public ElectricTrucks(String make, String model, int year, double maxCapacity, double autonomyRange) {
	    super(make, model, year, maxCapacity);
	    this.plateNumber = "ET" + counter++;
	    this.autonomyRange = autonomyRange;
	    }
	
	// Copy constructor
	public ElectricTrucks(ElectricTrucks other) {
		super(other);
		this.plateNumber = other.plateNumber;
		this.autonomyRange = other.autonomyRange;
	}

	// Getters 
	public String getPlateNumber() {
		return plateNumber;
	}

	public double getAutonomyRange() {
		return autonomyRange;
	}
	
	// Setters
	public void setPlateNumber(String plateNumber) {
		this.plateNumber = plateNumber;
	}

	public void setAutonomyRange(double autonomyRange) {
		this.autonomyRange = autonomyRange;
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

		ElectricTrucks otherETruck = (ElectricTrucks) otherObject;

		return super.equals(otherETruck) && Math.abs(this.autonomyRange - otherETruck.autonomyRange) <0.0000001;
	}

	// Override the toString method
	@Override
	public String toString() {
		return "\nPlate# " + plateNumber+super.toString()+ "\nAutonomy: " + autonomyRange + " km";

	}
}
