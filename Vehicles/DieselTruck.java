// ----------------------------------------------------------------------
// COMP 249 ASSIGNMENT 1 
// Written by: Ryan Medlej (40199472) && Roman Stikhin (40292040)
// ----------------------------------------------------------------------
package Vehicles;

public class DieselTruck extends Truck {
	
	// Initialize variables
	private static int counter = 1001;
	private String plateNumber;
	private int fuelTankCapacity;
	
	// Default constructor
	public DieselTruck(){
		super();
		this.fuelTankCapacity = 0;
		this.plateNumber = "N/A";
	}

	// Parameterized constructor
	public DieselTruck(String make, String model, int year, double maxCapacity, int fuelTankCapacity) {
		super(make, model, year, maxCapacity);
		this.plateNumber = "DT" + counter++;
		this.fuelTankCapacity = fuelTankCapacity;
	}
	
	// Copy constructor
	public DieselTruck(DieselTruck other) {
		super(other);
		this.plateNumber = other.plateNumber;
		this.fuelTankCapacity = other.fuelTankCapacity;
	}

	// Getters 
	public String getPlateNumber() {
		return plateNumber;
	}
	
	public int getFuelTankCapacity() {
		return fuelTankCapacity;
	}

	// Setters
	public void setPlateNumber(String plateNumber) {
		this.plateNumber = plateNumber;
	}

	public void setFuelTankCapacity(int fuelTankCapacity) {
		this.fuelTankCapacity = fuelTankCapacity;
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

		DieselTruck otherDTruck = (DieselTruck) otherObject;

		return super.equals(otherDTruck) && this.fuelTankCapacity == otherDTruck.fuelTankCapacity;
	}

	// Override the toString method
	@Override
	public String toString() {
		return "\nPlate# " + plateNumber+super.toString() + "\nFuel Tank: " + fuelTankCapacity + " L";
	}

}
