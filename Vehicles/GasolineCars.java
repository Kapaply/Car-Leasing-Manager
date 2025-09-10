// ----------------------------------------------------------------------
// COMP 249 ASSIGNMENT 1 
// Written by: Ryan Medlej (40199472) && Roman Stikhin (40292040)
// ----------------------------------------------------------------------
package Vehicles;

public class GasolineCars extends Car {
	
	// Initialize each variable
	private static int counter = 1001;
    private String plateNumber;
    
    // Default constructor
    public GasolineCars() {
    	super();
    }

    // Parameterized constructor
    public GasolineCars(String make, String model, int year, int maxPassengers) {
        super(make, model, year, maxPassengers);
        this.plateNumber = "GC" + counter++;
    }

    // Copy Constructor
    public GasolineCars(GasolineCars other) {
        super(other);
        this.plateNumber = other.plateNumber;
    }
    
    // Getters
	public String getPlateNumber() {
		return plateNumber;
	}
	
	// Setters
	public void setPlateNumber(String plateNumber) {
		this.plateNumber = plateNumber;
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
	    
	    GasolineCars otherCar = (GasolineCars) otherObject;

	    return super.equals(otherCar) && this.maxPassengers == otherCar.maxPassengers;
	}
    
    // Override the toString method
    @Override
    public String toString() {
        return"\nPlate# " + plateNumber+ super.toString() ;
    }
}



