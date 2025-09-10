// ----------------------------------------------------------------------
// COMP 249 ASSIGNMENT 1 
// Written by: Ryan Medlej (40199472) && Roman Stikhin (40292040)
// ----------------------------------------------------------------------
package Vehicles;

public class ElectricCars extends Car {

	private static int counter = 1001;
	private String plateNumber;
	private double autonomyRange;
	
	// Default constructor
	public ElectricCars() {
		super();
		this.autonomyRange = 0.0;
		this.plateNumber = "N/A";
	}

	// Parameterized constructor
	public ElectricCars(String make, String model, int year, int maxPassengers, double autonomyRange) {
		super(make, model, year, maxPassengers);
		this.plateNumber = "EC" + counter++;
		this.autonomyRange = autonomyRange;
	}

	// Copy Constructor
	public ElectricCars(ElectricCars other) {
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

		ElectricCars otherECar = (ElectricCars) otherObject;

		return super.equals(otherECar) && Math.abs(this.autonomyRange - otherECar.autonomyRange) <0.0000001;
	}

	// Override the toString method
	@Override
	public String toString() {
		return  "\nPlate# " + plateNumber+super.toString() + "\n Autonomy: " + autonomyRange + " km" ;
	}
}
