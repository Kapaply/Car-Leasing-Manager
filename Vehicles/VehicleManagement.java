// ----------------------------------------------------------------------
// COMP 249 ASSIGNMENT 1 
// Written by: Ryan Medlej (40199472) && Roman Stikhin (40292040)
// ----------------------------------------------------------------------
package Vehicles;

// Import scanner to detect user input
import java.util.Scanner;

public class VehicleManagement {
	
	 // List all electric trucks in the array
	 public static int listElectricTrucks(ElectricTrucks[] vehicles) {
		 int length = 0;
		 
	        for (int i =0; i< vehicles.length; i++) {
	        	if (vehicles[0] == null) {
                    System.out.println("\nThere are no electric trucks!");
                    break;}
	        	if (i ==0) {
	        		System.out.println("========================================");
	        		System.out.println("      Listing all Electric Trucks");
	        		System.out.println("========================================");
	        	}
	            if (vehicles[i] != null) {
	            	
	            	System.out.println("Electric Truck#"+(i+1));            
	                System.out.println(vehicles[i].toString());
	                System.out.println("--------------------------------------");
	               length++;
	            }
	            else 
	            	break;
	        }
	        return length;
	    }
	    
	 	// List all diesel trucks in the array
	    public static int listDieselTrucks(DieselTruck[] vehicles) {
	    	int length = 0;
	    	for (int i =0; i< vehicles.length; i++) {	    		 
	    		if (vehicles[0] == null) {
                    System.out.println("\nThere are no diesel trucks!");
                    break;}
	    		if (i ==0) {
	        		System.out.println("========================================");
	        		System.out.println("      Listing all Diesel Trucks");
	        		System.out.println("========================================");
	        	}
	            if (vehicles[i] != null) {
	            	System.out.println("Diesel Truck#"+(i+1));            
	                System.out.println(vehicles[i].toString());
	                System.out.println("--------------------------------------");
	                length++;
	            }
	            else 
	            	break;
	    	}
	    	return length;
	    }
	    
	    // List all electric cars in the array
	    public static int listElectricCars(ElectricCars[] vehicles) {
	    	int length = 0;
	        for (int i =0; i< vehicles.length; i++) {	        	 
	        	if (vehicles[0] == null) {
                    System.out.println("\nThere are no electric cars!");
                    break;}
	        	if (i ==0) {
	        		System.out.println("========================================");
	        		System.out.println("      Listing all Electric Cars");
	        		System.out.println("========================================");
	        	}
	            if (vehicles[i] != null) {
	            	System.out.println( "Electric car#"+(i+1));
	                System.out.println(vehicles[i].toString());
	                System.out.println("--------------------------------------");
	                length++;	             
	            }
	        }
	        return length;
	    }
	    
	    // List all gasoline cars in the array
	    public static int listGasolineCars(GasolineCars[] vehicles) {
	    	int length = 0;
	        for (int i =0; i< vehicles.length; i++) {
	        	 
	        	if (vehicles[0] == null) {
                    System.out.println("\nThere are no gasoline cars!");
                    break;}
	        	if (i ==0) {
	        		System.out.println("========================================");
	        		System.out.println("      Listing all Gasoline Cars");
	        		System.out.println("========================================");
	        	}
	            if (vehicles[i] != null) {
	            	System.out.println("Gasoline car#"+(i+1));            
	                System.out.println(vehicles[i].toString());
	                System.out.println("--------------------------------------");
	             length++;
	            }
	            else 
	            	break;
	        }
	        return length;
	    }
	    
   	    // List all vehicles in the array
	    public static void listAll(ElectricTrucks[] electricTrucks, DieselTruck[] dieselTrucks, 
                ElectricCars[] electricCars, GasolineCars[] gasolineCars) {
	    	System.out.println("\n==== Listing All Vehicles ====");
	    	listElectricTrucks(electricTrucks);
	    	listDieselTrucks(dieselTrucks);
	    	listElectricCars(electricCars);
	    	listGasolineCars(gasolineCars);
	    }


	  // 
	  public static Vehicle findVehicleByModel(Vehicle[] vehicles, String model) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle != null && vehicle.getModel().equalsIgnoreCase(model)) {
                return vehicle;
            }
        }
        return null;
    }


	 // Update electric trucks 
    public static void updateVehicle(ElectricTrucks[] vehicles, int index, Scanner keyboard) {
        if (index < 0 || index >= vehicles.length || vehicles[index] == null) {
            System.out.println("Please enter a valid number!");
            return;
        }

        int choice;
        do {
            System.out.print("\nWhat would you like to update? " +
                    "\n  1. Make" +
                    "\n  2. Model" +
                    "\n  3. Year" +
                    "\n  4. Max Capacity" +
                    "\n  5. Autonomy Range"+
                    "\n  6. Go back\n" +
                    "\nPlease enter your choice > ");
            choice = keyboard.nextInt();
            keyboard.nextLine(); // Consume newline

            if (choice < 1 || choice > 7) {
                System.out.println("Please enter a valid number.");
            }
        } while (choice < 1 || choice > 7);

        switch (choice) {
        // Set the new variables
            case 1:
                System.out.print("Please enter the new make: ");
                String newMake = keyboard.nextLine();
                vehicles[index].setMake(newMake);
              
                break;
            case 2:
                System.out.print("Please enter the new model: ");
                String newModel = keyboard.nextLine();
                vehicles[index].setModel(newModel);
                System.out.print("Updated succesfully! ");
                break;
            case 3:
                System.out.print("Please enter the new year: ");
                int newYear = keyboard.nextInt();
                vehicles[index].setYear(newYear);
               
                break;
            case 4:
                System.out.print("Please enter the new max capacity: ");
                double newMaxCapacity = keyboard.nextDouble();
                vehicles[index].setMaxCapacity(newMaxCapacity);
              
                break;
            case 5:
                System.out.print("Please enter the new autonomy range: ");
                double newAutonomyRange = keyboard.nextDouble();
                vehicles[index].setAutonomyRange(newAutonomyRange);
               
                break;
                
            case 6:
                System.out.println("Returning to the previous menu.");
                break;
                
            
        }
        if (choice !=7)
        System.out.print("Updated succesfully.\n");
        }
        
        // Update electric cars 
        public static void updateVehicle(ElectricCars[] vehicles, int index, Scanner keyboard) {
            if (index < 0 || index >= vehicles.length || vehicles[index] == null) {
                System.out.println("Please enter a valid number!.");
                return;
            }

            int choice;
            do {
                System.out.print("\nWhat would you like to update? " +
                        "\n  1. Make" +
                        "\n  2. Model" +
                        "\n  3. Year" +
                        "\n  4. Max Passengers" +
                        "\n  5. Autonomy Range" +
                        "\n  6. Go back\n"+
                        "\nPlease enter your choice > ");
                choice = keyboard.nextInt();
                keyboard.nextLine(); 

                if (choice < 1 || choice > 7) {
                    System.out.println("Please enter a valid number.");
                }
            } while (choice < 1 || choice > 7);

            switch (choice) {
            // Set the new variables
                case 1:
                    System.out.print("Please enter the new make: ");
                    String newMake = keyboard.nextLine();
                    vehicles[index].setMake(newMake);
                    break;
                case 2:
                    System.out.print("Please enter the new model: ");
                    String newModel = keyboard.nextLine();
                    vehicles[index].setModel(newModel);
                    break;
                case 3:
                    System.out.print("Please enter the new year: ");
                    int newYear = keyboard.nextInt();
                    vehicles[index].setYear(newYear);
                    break;
                case 4:
                    System.out.print("Please enter the new max passengers: ");
                    int newMaxPassengers = keyboard.nextInt();
                    vehicles[index].setMaxPassengers(newMaxPassengers);
                    break;
                case 5:
                    System.out.print("Please enter the new autonomy range: ");
                    double newAutonomyRange = keyboard.nextDouble();
                    vehicles[index].setAutonomyRange(newAutonomyRange);
                    break;
                case 6:
                    System.out.println("Returning to the previous menu.");
                    break;
                
            }
            if (choice !=7)
        System.out.println("Updated successfully.\n");
    }
        
        // Update diesel trucks 
        public static void updateVehicle(DieselTruck[] vehicles, int index, Scanner keyboard) {
            if (index < 0 || index >= vehicles.length || vehicles[index] == null) {
                System.out.println("Please enter a valid number!");
                return;
            }

            int choice;
            do {
                System.out.print("\nWhat would you like to update? " +
                        "\n  1. Make" +
                        "\n  2. Model" +
                        "\n  3. Year" +
                        "\n  4. Max Capacity" +
                        "\n  5. Autonomy Range" +
                        "\n  6. Go back\n"+
                        "\nPlease enter your choice > ");
                choice = keyboard.nextInt();
                keyboard.nextLine(); // Consume newline

                if (choice < 1 || choice > 7) {
                    System.out.println("Please enter a valid number.");
                }
            } while (choice < 1 || choice > 7);

            switch (choice) {
            // Set the new variables
                case 1:
                    System.out.print("Please enter the new make: ");
                    String newMake = keyboard.nextLine();
                    vehicles[index].setMake(newMake);
                    break;
                case 2:
                    System.out.print("Please enter the new model: ");
                    String newModel = keyboard.nextLine();
                    vehicles[index].setModel(newModel);
                    break;
                case 3:
                    System.out.print("Please enter the new year: ");
                    int newYear = keyboard.nextInt();
                    vehicles[index].setYear(newYear);
                    break;
                case 4:
                    System.out.print("Please enter the new max capacity: ");
                    int newMaxCapacity = keyboard.nextInt();
                    vehicles[index].setMaxCapacity(newMaxCapacity);
                    break;
                case 5:
                    System.out.print("Please enter the new autonomy range: ");
                    int newFuelTankCapacity = keyboard.nextInt();
                    vehicles[index].setFuelTankCapacity(newFuelTankCapacity);
                    break;
                case 6:
                	System.out.println("Returning to the previous menu.");
                    break;
               
            }
            if (choice !=7)
        System.out.println("Updated successfully.");
    }
        // Update Gasoline Cars
        public static void updateVehicle(GasolineCars[] vehicles, int index, Scanner keyboard) {
            if (index < 0 || index >= vehicles.length || vehicles[index] == null) {
                System.out.println("Invalid vehicle index.");
                return;
            }

            int choice;
            do {
                System.out.print("\nWhat would you like to update? " +
                        "\n  1. Make" +
                        "\n  2. Model" +
                        "\n  3. Year" +
                        "\n  4. Max Passengers" +
                        "\n  5. Go back\n" +
                        "\nPlease enter your choice > ");
                choice = keyboard.nextInt();
                keyboard.nextLine(); // Consume newline

                if (choice < 1 || choice > 7) {
                    System.out.println("Please enter a valid number.");
                }
            } while (choice < 1 || choice > 7);

            switch (choice) {
                case 1:
                    System.out.print("Please enter the new make: ");
                    String newMake = keyboard.nextLine();
                    vehicles[index].setMake(newMake);
                    break;
                case 2:
                    System.out.print("Please enter the new model: ");
                    String newModel = keyboard.nextLine();
                    vehicles[index].setModel(newModel);
                    break;
                case 3:
                    System.out.print("Please enter the new year: ");
                    int newYear = keyboard.nextInt();
                    vehicles[index].setYear(newYear);
                    break;
                case 4:
                    System.out.print("Please enter the new max passengers: ");
                    int newMaxPassengers = keyboard.nextInt();
                    vehicles[index].setMaxPassengers(newMaxPassengers);
                    break;
                case 5:
                	System.out.println("Returning to the previous menu.");
                    break;
                	
            }
            if (choice !=6)
        System.out.println("Updated successfully.");
    }
       
            public static double getLargestElectricTruck(ElectricTrucks[] etlist) {
                if (etlist[0] == null || etlist.length == 0) {
                    System.out.println("There are no electric trucks!");
                    return 0;
                }

                double largest = etlist[0].getMaxCapacity();
                ElectricTrucks e1 = etlist[0]; // Initialize with first truck to avoid null reference

                for (int i = 1; i < etlist.length; i++) {
                    if (etlist[i] == null) {
                        break;
                    }
                    if (etlist[i].getMaxCapacity() > largest) {
                        largest = etlist[i].getMaxCapacity();
                        e1 = etlist[i];
                    }
                }
                System.out.println("\nThe largest electric truck is: " + e1.toString());
                return largest;
            }
      
            
            // The get largest trucks methods
            public static double getLargestDieselTruck(DieselTruck[] dtlist) {
                if (dtlist[0] ==null|| dtlist.length == 0) {
                    System.out.println("There are no diesel trucks!");
                    return 0;
                }

                double largest = dtlist[0].getMaxCapacity();
                DieselTruck d1 = dtlist[0]; // Initialize with first truck

                for (int i = 1; i < dtlist.length; i++) {
                    if (dtlist[i] == null) {
                        break;
                    }
                    if (dtlist[i].getMaxCapacity() > largest) {
                        largest = dtlist[i].getMaxCapacity();
                        d1 = dtlist[i];
                    }
                }
                System.out.println("\nThe largest diesel truck is: " + d1.toString());
                return largest;
            }
            

			public static void getLargestTruck(DieselTruck[] DT_list, ElectricTrucks[] ET_list) {
				if (DT_list[0] == null && ET_list[0] == null) {
					System.out.println("There are no electric trucks or diesel trucks!");
					
				}
				else {
				double largestDT = DT_list[0].getMaxCapacity();
				
				for (DieselTruck dTruck : DT_list) {
					if(dTruck == null)
						break;
					if (dTruck != null && dTruck.getMaxCapacity() > largestDT) {
						largestDT = dTruck.getMaxCapacity();
					}
				   }
				
				double largestET = ET_list[0].getMaxCapacity();
				for (ElectricTrucks eTruck : ET_list) {
					if(eTruck == null)
						break;
					if (eTruck != null && eTruck.getMaxCapacity() > largestET) {
						largestET = eTruck.getMaxCapacity();
					}
				   }
				
				if(largestET==largestDT) {
					System.out.println("The largest truck in general is: ");
					
					for(ElectricTrucks eTruck: ET_list) {
						if (largestET==eTruck.getMaxCapacity()) {
							System.out.println(eTruck);						
						}
					}
					
					for(DieselTruck dTruck:DT_list) {
						if (largestET==dTruck.getMaxCapacity()) {
							System.out.println(dTruck);
							
						}
					}
				}
				
				if (largestET>largestDT) {
					System.out.println("The largest truck in general is: ");
					for(ElectricTrucks eTruck: ET_list) {
						if(eTruck == null)
							break;
						if (largestET==eTruck.getMaxCapacity()) {
							System.out.println(eTruck);
							
						}
					}
				}
				
				else {
					System.out.println("The largest truck in general is: ");
					for(DieselTruck dTruck:DT_list) {
						if(dTruck == null)
							break;
						if (largestET==dTruck.getMaxCapacity()) {
							System.out.println(dTruck);
							
						}
					}
				}
		   	  }
			}
			
			 // The method that will create a copy of the electric cars array by simply copying them to a new array.
			 public static ElectricCars[] copyVehicles(ElectricCars[] vehicles) {
				 int copied = 0;
		        if (vehicles == null) {
		            return null;
                       		        }
			    ElectricCars[] copiedVehicles = new ElectricCars[vehicles.length];
			    for (int i = 0; i < vehicles.length; i++) {
			      if (vehicles[i] == null) {
			    	  break;		    	  
			      }
			    copied++;
	            copiedVehicles[i] = new ElectricCars(vehicles[i]);
			        }
			    System.out.println("\nSuccessfully copied "+ copied+ " electric cars into a new array.");
		        return copiedVehicles;
		        
			    }
			

 }

        	
     

