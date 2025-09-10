// ----------------------------------------------------------------------
// COMP 249 ASSIGNMENT 1 
// Written by: Ryan Medlej (40199472) && Roman Stikhin (40292040)
// ----------------------------------------------------------------------

/*The following code was designed to give the user two initial options, a pre-defined scenario where the code will run everything it is required to
without receiving any input from the user, or they can choose to enter the menu. If they choose to enter the menu, it will then start with welcoming the user
and presenting them with a few options to choose from. Since this code was designed to be used by employees at a car rental company, it will allow them to 
add/remove/update vehicles or clients. Lease a vehicle to a client, check if a vehicle is already leased, remove a vehicle from a client.
It will also list all the needed information, and offers a few additional operations.*/


package Drivers;
// Import the needed packages
import Vehicles.*;
import Clients.*;
// Import scanner to detect user input
import java.util.Scanner;

public class DriverClass {
	
	// Initialize each array, with enough space to fit the companies needs
	private static Client[] CL_list = new Client[50000];

	private static DieselTruck[] DT_list = new DieselTruck[1000];

	private static ElectricTrucks[] ET_list = new ElectricTrucks[1000];

	private static ElectricCars[] EC_list = new ElectricCars[1000];

	private static GasolineCars[] GC_list = new GasolineCars[1000];
	
	
	// Merge all of the vehicle arrays into one 
	public static Vehicles.Vehicle[] mergeVehicleArrays(Vehicles.ElectricTrucks[] et, Vehicles.DieselTruck[] dt,
			Vehicles.ElectricCars[] ec, Vehicles.GasolineCars[] gc) {

		int count = 0;
		
		// Check each array, if it isn't null, add 1 to the count. This way we create an array with the exact size needed.
		for (int i = 0; i < et.length; i++) {
			if (et[i] != null)
				count++;
		}

		for (int i = 0; i < dt.length; i++) {
			if (dt[i] != null)
				count++;
		}

		for (int i = 0; i < ec.length; i++) {
			if (ec[i] != null)
				count++;
		}
		for (int i = 0; i < gc.length; i++) {
			if (gc[i] != null)
				count++;
		}

		Vehicles.Vehicle[] all = new Vehicles.Vehicle[count];
		int index = 0;
		for (int i = 0; i < et.length; i++) {
			if (et[i] != null)
				all[index++] = et[i];
		}
		for (int i = 0; i < dt.length; i++) {
			if (dt[i] != null)
				all[index++] = dt[i];
		}
		for (int i = 0; i < ec.length; i++) {
			if (ec[i] != null)
				all[index++] = ec[i];
		}
		for (int i = 0; i < gc.length; i++) {
			if (gc[i] != null)
				all[index++] = gc[i];
		}

		return all;
	}

	public static void main(String[] args) {
		
		Scanner keyboard = new Scanner(System.in);
		
		// Initialize each needed variable, while I'm aware that I do not need these many choice variables, i find it easier to keep track of what is going on in my code.
		
		int choice;
		int choice_2;
		int choice_3;
		int choice_4;
	
		int ans = 0;
		
		int year;
		int ecPassengers;
		int dtFuelTank;
		int gcPassengers;
		int length = 0;
		
		double etCapacity;
		double dtCapacity;
		double ecAutonomy;
		double etAutonomy;
		
		String make;
		String model;
		
		// Ask the user if they would like a predefined scenario or if they would just like to enter the menu
		while(ans != 2 && ans!=1) {
		System.out.print("Welcome to the Royal-Rentals client & vehicle manager made by Ryan medlej and Roman Stikhin, would you like a:"
				+ "\n  1. Predefine Scenario"
				+ "\n  2. Enter the menu"
				+ "\nYour choice > ");
	    ans = keyboard.nextInt();
	    
	    // I will have this if statement in each loop to ensure that the user is aware that their input is invalid.
	    if (ans>2 || ans<1)
	    	System.out.println("Please enter a valid number! (1-2)");
	        continue;
		}
		
		if (ans == 1) {
			
			System.out.println("Displaying vehicle information: ");
			// Initialize each vehicle and print it out
			ElectricTrucks et1 = new ElectricTrucks("Ferrari", "F140", 21, 32 , 56);
			ElectricTrucks et2 = new ElectricTrucks("Rolls Royce", "G360", 20, 30 , 50);
			ElectricTrucks et3 = new ElectricTrucks("Joe Biden", "Z221", 20, 30 , 50);
			ElectricTrucks et4 = new ElectricTrucks("Donald trump", "9820", 20, 30 , 50);
			
			System.out.println(et1.toString());
			System.out.println(et2.toString());
			System.out.println(et3.toString());
			System.out.println(et4.toString());
			
			DieselTruck dt1 = new DieselTruck("Toyota","x1", 22, 1 ,4);
			DieselTruck dt2 = new DieselTruck("Mercedes","x1", 22, 1 ,4);
			DieselTruck dt3 = new DieselTruck("Laval","x1", 22, 1 ,4);
			DieselTruck dt4 = new DieselTruck("Montreal","x1", 22, 1 ,4);
			
			System.out.println(dt1.toString());
			System.out.println(dt2.toString());
			System.out.println(dt3.toString());
			System.out.println(dt4.toString());
		
			GasolineCars gc1 = new GasolineCars("Lamborghini","G7",4,5);
			GasolineCars gc2 = new GasolineCars("Lamborghini","G7",4,5);
			GasolineCars gc3 = new GasolineCars("Ferrari","G7",4,5);
			GasolineCars gc4 = new GasolineCars("Rolls royce","G7",4,5);
			
			System.out.println(gc1.toString());
			System.out.println(gc2.toString());
			System.out.println(gc3.toString());
			System.out.println(gc4.toString());
					
			ElectricCars ec1 = new ElectricCars("Tesla","E7",4,5,20.5);
			ElectricCars ec2 = new ElectricCars("Tesla","E6",4,5,22.2);
			ElectricCars ec3 = new ElectricCars("Tesla","E4",4,5,21.3);
			ElectricCars ec4 = new ElectricCars("Tesla","E4",4,5,20.5);
			
			System.out.println(ec1.toString());
			System.out.println(ec2.toString());
			System.out.println(ec3.toString());
			System.out.println(ec4.toString());
			
			Client c1 = new Client("1","Ryan medlej", 101, "medlejryan@gmail.com");
			Client c2 = new Client("123","Pedro Alonso", 96170799009L, "medlejryan@gmail.com");
			Client c3 = new Client("1234","Ryan medlej", 101, "medlejryan@gmail.com");
			Client c4 = new Client("12","Ryan medlej", 101, "medlejryan@gmail.com");
			
			System.out.println("\n===============================================");	
			System.out.println("\n          Testing the equals method");
			System.out.println("\n===============================================");
			
			// Test out the equals method
			System.out.println("Does ec1 equal dt4?");
			System.out.println(ec1.equals(dt4));
			System.out.println("Does et1 equal et4?");
			System.out.println(et1.equals(et4));
			System.out.println("Does gc1 equal gc2?");
			System.out.println(gc1.equals(gc2));
			
			// Add each of them to their respective arrays
			ET_list [0] = et1;
			ET_list [1] = et2;
			ET_list [2] = et3;
			ET_list [3] = et4;
			
			DT_list [0] = dt1;
			DT_list [1] = dt2;
			DT_list [2] = dt3;
			DT_list [3] = dt4;
			
			EC_list [0] = ec1;
			EC_list [1] = ec2;
			EC_list [2] = ec3;
			EC_list [3] = ec4;
			
			GC_list [0] = gc1;
			GC_list [1] = gc2;
			GC_list [2] = gc3;
			GC_list [3] = gc4;
			
			CL_list [0] = c1;
			CL_list [1] = c2;
			CL_list [2] = c3;
			CL_list [3] = c4;
		
			// Merge the arrays into one
			DriverClass.mergeVehicleArrays(ET_list, DT_list, EC_list, GC_list);
			
			// Get the largest diesel truck
			VehicleManagement.getLargestDieselTruck(DT_list);
			
			// Create a copy of the electric car array
			VehicleManagement.copyVehicles(EC_list);
			
		}
		
		else if (ans ==2){
			
		// Welcome the user
		System.out.println("==================================================================================");
		System.out.println("              Welcome to the Royal-Rentals client & vehicle manager!");
		System.out.println("==================================================================================");

		do {
			System.out.print("\nPlease select one of the following options: "+
					"\n  1.Vehicle Management"+
					"\n  2.Client Management"+
					"\n  3.Leasing Operations"+
					"\n  4.Additional Operations"+
					"\n  5.Quit"+
					"\nPlease enter your choice > ");
			
			choice = keyboard.nextInt();
			if (choice > 5 || choice<1) {
				System.out.println("Please enter a valid choice! (1-5)");
				continue;
			}
			
			switch (choice) {
		
			
			case 1:
				do {
					System.out.print("\nPlease select one of the following options: "+
							"\n  1.Add a vehicle"+
							"\n  2.Delete a vehicle"+
							"\n  3.Update vehicle information"+
							"\n  4.List all vehicles by category"+
							"\n  5.Return to home page"+
							"\nPlease enter your choice > ");
					
					choice_2 = keyboard.nextInt();
					
					if (choice_2>5||choice_2<1)
						System.out.println("Please enter a valid number! (1-5)");
					
					// Many switch cases will be created, each will depend on the user input.
					switch (choice_2) {
					
					case 1:
						// Add a vehicle 
					    do {
					        System.out.print("\nWhich vehicle would you like to add? " +
					                "\n  1.Electric Truck" +
					                "\n  2.Electric Car" +
					                "\n  3.Diesel Truck" +
					                "\n  4.Gasoline Car" +
					                "\n  5.Go back" +
					                "\nPlease enter your choice > ");

					        choice_3 = keyboard.nextInt();
					        keyboard.nextLine(); 
					        
					        if (choice_3 < 1 || choice_3 > 5) {
					            System.out.println("Please enter a valid number! (1-5)");
					            continue;
					        }
					        
					        if (choice_3 == 5) break;
					        // Since each vehicle has a make model and a year, i wont need to create a switch case yet.
					        boolean full = false;
					        // Check if there is space
					        switch (choice_3) {
					        
					        case 1:
					        	if (ET_list[ET_list.length-1]!=null) {
					        		System.out.println("There is no space for electric trucks!");
					        		full = true;
					        		break;
					        		
					        	}
					        case 2:
					        	if (EC_list[EC_list.length-1]!=null) {
					        		System.out.println("There is no space for electric cars!");
					        		full = true;
					        		break;
					        		
					        	}
					        case 3:
					        	if (DT_list[DT_list.length-1]!=null) {
					        		System.out.println("There is no space for diesel trucks!");
					        		full = true;
					        		break;
					        		
					        	}
					        case 4:
					        	if (GC_list[GC_list.length-1]!=null) {
					        		System.out.println("There is no space for gasoline cars!");
					        		full = true;
					        		break;
					        		
					        	}
					        					        
					        }
					        if (full == true) {
					        	break;
					        }
					        // Since each vehicle has a make model and a year, i wont need to create a switch case yet.
					        System.out.print("Enter make: ");
					        make = keyboard.nextLine();
					        
					        System.out.print("Enter model: ");
					        model = keyboard.nextLine();
					        
					        System.out.print("Enter year: ");
					        year = keyboard.nextInt();
					        
					        

					        // Now I create the switch case depending on what vehicle they would like to add
					        switch (choice_3) {
					            case 1:
					            	
					                System.out.print("Enter max capacity: ");
					                etCapacity = keyboard.nextInt();
					                System.out.print("Enter autonomy range: ");
					                etAutonomy = keyboard.nextDouble();
					                
					                // Check if an element in the array is null, if it is then add a new 
					                for (int i = 0; i < ET_list.length; i++) {
					                    if (ET_list[i] == null) {
					                        ET_list[i] = new ElectricTrucks(make, model, year, etCapacity, etAutonomy);
					                        System.out.println("Electric Truck added successfully!");
					                        break;
					                    }
					                }
					                break;

					            case 2:
					                System.out.print("Enter max passengers: ");
					                ecPassengers = keyboard.nextInt();
					                System.out.print("Enter autonomy range: ");
					                ecAutonomy = keyboard.nextInt();
					                
					                // Check if an element in the array is null, if it is then add a new 
					                for (int i = 0; i < EC_list.length; i++) {
					                    if (EC_list[i] == null) {
					                        EC_list[i] = new ElectricCars(make, model, year, ecPassengers, ecAutonomy);
					                        System.out.println("Electric Car added successfully!");
					                        break;
					                    }
					                }
					                break;

					            case 3:
					                System.out.print("Enter max capacity: ");
					                dtCapacity = keyboard.nextDouble();
					                System.out.print("Enter fuel tank capacity: ");
					                dtFuelTank = keyboard.nextInt();
					                
					                // Check if an element in the array is null, if it is then add a new 
					                for (int i = 0; i < DT_list.length; i++) {
					                    if (DT_list[i] == null) {
					                        DT_list[i] = new DieselTruck(make, model, year, dtCapacity, dtFuelTank);
					                        System.out.println("Diesel Truck added successfully!");
					                        break;
					                    }
					                }
					                break;

					            case 4:
					                System.out.print("Enter max passengers: ");
					                gcPassengers = keyboard.nextInt();
					                
					                
					                // Check if an element in the array is null, if it is then add a new 
					                for (int i = 0; i < GC_list.length; i++) {
					                    if (GC_list[i] == null) {
					                        GC_list[i] = new GasolineCars(make, model, year, gcPassengers);
					                        System.out.println("Gasoline Car added successfully!");
					                        break;
					                    }
					                }
					                break;
					        }
					    } while (choice_3 != 5);
					    break;
					    
					case 2:
						// Remove vehicle case
						 do {
						 System.out.print("\nWhich vehicle would you like to remove? " +
					               "\n  1.Electric Truck" +
					               "\n  2.Electric Car" +
					               "\n  3.Diesel Truck" +
					               "\n  4.Gasoline Car" +
					               "\n  5.Go back" +
					               "\nPlease enter your choice > ");
						    choice_3 = keyboard.nextInt();
						    
						    
					        
					        if (choice_3 < 1 || choice_3 > 5) {
					            System.out.println("Please enter a valid number! (1-5)");
					            continue;
					        }
					        
					        if (choice_3 == 5) break;
					        
					        switch (choice_3) {
					        
					         // Electric Cars case
					        case 1:
					        	
					        do {
					        	System.out.println("\nPlease select the number of the truck you would like to remove, or press 0 to return back:");
					        	if (ET_list[0] ==null) {
									 System.out.println("There are no electric trucks!");
									 break;
								 }
					        	// Call the list method
					        	length = VehicleManagement.listElectricTrucks(ET_list);
					            
					        	System.out.println("\nYour choice > ");
					        	choice_4 = keyboard.nextInt();
					        	
					        	if (choice_4 ==0)
					        		break;
					        	if (choice_4 > length ||choice_4<0) {
					        		System.out.println("Please pick a valid number!");
					        		continue ;}
					        	// Will shift each element in the array to the left, starting at user input.			        	
					        	for (int i = choice_4 -1; i < ET_list.length - 1; i++) {
					                ET_list[i] = ET_list[i + 1];
					            }
					            // Set the last element to null after shifting
					            ET_list[ET_list.length - 1] = null;

					            System.out.println("Truck removed.");
					        }while(choice>length);
					        	
					        	break;
					      
					        // Electric Trucks case
					        case 2:
					           do {					                
					        	   System.out.println("\nPlease select the number of the car you would like to remove, or press 0 to return back:");
					        	   
					                if (EC_list[0] ==null) {
										 System.out.println("There are no electric trucks!");
										 break;
									 }
					               
					                length = VehicleManagement.listElectricCars(EC_list);
					                
					                System.out.println("\nYour choice > ");
					                choice_4 = keyboard.nextInt();

					                if (choice_4 == 0) break;
					                if (choice_4 > length ||choice_4<0) {
					                    System.out.println("Please pick a valid number!");
					                    continue;
					                }

					             // Will shift each element in the array to the left, starting at user input.	
					                for (int i = choice_4 - 1; i < EC_list.length - 1; i++) {
					                    EC_list[i] = EC_list[i + 1];
					                }
					             // Set the last element to null after shifting
					                EC_list[EC_list.length - 1] = null;

					                System.out.println("Car removed.");
					           } while (choice_4 > length);

					            
					            break;

					        // Diesel Truck Case
					        case 3:
					            do {
					                System.out.println("\nPlease select the number of the truck you would like to remove, or press 0 to return back:");
					                if (DT_list[0] ==null) {
										 System.out.println("There are no diesel trucks!");
										 break;
									 }
					                
					                // list all diesel trucks
					                length = VehicleManagement.listDieselTrucks(DT_list);

					                System.out.println("\nYour choice > ");
					                choice_4 = keyboard.nextInt();

					                if (choice_4 == 0) break;
					                if (choice_4 > length ||choice_4<0) {
					                    System.out.println("Please pick a valid number!");
					                    continue;
					                }

					             // Will shift each element in the array to the left, starting at user input.	
					                for (int i = choice_4 - 1; i < DT_list.length - 1; i++) {
					                    DT_list[i] = DT_list[i + 1];
					                }
					             // Set the last element to null after shifting
					                DT_list[DT_list.length - 1] = null;

					                System.out.println("Truck removed.");

					            } while (choice_4 > length);
					            break;

					        // Gasoline Car Case
					        case 4:
					            do {
					                System.out.println("\nPlease select the number of the car you would like to remove, or press 0 to return back:");
					                if (GC_list[0] ==null) {
										 System.out.println("There are no gasoline cars!");
										 break;
									 }

					                // list all gasoline cars
					                length = VehicleManagement.listGasolineCars(GC_list);

					                System.out.println("\nYour choice > ");
					                choice_4 = keyboard.nextInt();

					                if (choice_4 == 0) break;
					                if (choice_4 > length ||choice_4<0) {
					                    System.out.println("Please pick a valid number!");
					                    continue;
					                }

					             // Will shift each element in the array to the left, starting at user input.	
					                for (int i = choice_4 - 1; i < GC_list.length - 1; i++) {
					                    GC_list[i] = GC_list[i + 1];
					                }
					             // Set the last element to null after shifting
					                GC_list[GC_list.length - 1] = null;

					                System.out.println("Car removed.");

					            } while (choice_4 > length);
					            break;
					          }			        	
					        }while (choice_3!=5);
						 break;
					
					// Update Vehicles
					case 3:
						
						do {
							
							 System.out.print("\nWhich vehicle would you like to update? " +
						               "\n  1.Electric Truck" +
						               "\n  2.Electric Car" +
						               "\n  3.Diesel Truck" +
						               "\n  4.Gasoline Car" +
						               "\n  5.Go back" +
						               "\nPlease enter your choice > ");
							 choice_3 = keyboard.nextInt(); 
							 if (choice_3>5||choice_3<1)
							    System.out.println("Please enter a valid number! (1-5)");
							 
							 switch (choice_3) {
							 
							 case 1:
								 // Check if the array is empty
								 if (ET_list[0] ==null) {
									 System.out.println("There are no electric trucks!");
									 break;
								 }
								 else 
								 // Call the list method
								 VehicleManagement.listElectricTrucks(ET_list);
								 System.out.print("Your choice > ");
								 choice_4 = keyboard.nextInt();
								 if (choice_4 == 0) 
									 break;
								 
								 // Call the update method 
			                    VehicleManagement.updateVehicle(ET_list, choice_4 - 1, keyboard);	 
								 break;
								 
							 case 2:
								// Check if the array is empty
								 if (EC_list[0] ==null) {
									 System.out.println("There are no electric cars!");
									 break;
								 }
								// Call the list method
								 VehicleManagement.listElectricCars(EC_list);
								 System.out.print("Your choice > ");
								 choice_4 = keyboard.nextInt();
								 if (choice_4 == 0) 
								      break;
								 
								 // Call the update method 								 
								 VehicleManagement.updateVehicle(EC_list, choice_4 - 1, keyboard);
								   break;
								   
							 case 3:
								// Check if the array is empty
								 if (DT_list[0] ==null) {
									 System.out.println("There are no diesel trucks!");
									 break;
								 }
								// Call the list method
								 VehicleManagement.listDieselTrucks(DT_list);
								 System.out.print("Your choice > ");
								 choice_4 = keyboard.nextInt();
								 if (choice_4 == 0) 
								      break;
								 
								 // Call the update method 
								 VehicleManagement.updateVehicle(DT_list, choice_4 - 1, keyboard);
								   break;
								   
							 case 4:
								// Check if the array is empty
								 if (GC_list[0] ==null) {
									 System.out.println("There are no gasoline cars!");
									 break;
								 }
								// Call the list method
								 VehicleManagement.listGasolineCars(GC_list);
								 System.out.print("Your choice > ");
								 choice_4 = keyboard.nextInt();
								 if (choice_4 == 0) 
								      break;

								 // Call the update method 
								 VehicleManagement.updateVehicle(GC_list, choice_4 - 1, keyboard);
								   break;
						 
							 }
							 
						}while (choice_3!=5);
				
					case 4:
						// Call the listAll method
						VehicleManagement.listAll(ET_list, DT_list, EC_list, GC_list);
						break;
				}
			
				} while (choice_2 != 5);
				
				break;
				
			case 2:
				do {
					System.out.print("\nPlease select one of the following options: "+
							"\n  1.Add a client"+
							"\n  2.Edit a client"+
							"\n  3.Delete a client"+
							"\n  4.Return to home page"+
							"\nPlease enter your choice > ");
					
                    choice_2 = keyboard.nextInt();
					keyboard.nextLine();
					
					if (choice_2>4||choice_2<1)
					System.out.println("Please enter a valid number! (1-4)");
					
					System.out.println("");
					switch(choice_2) {
					 case 1:
						 // Call the addclient method
						 ClientManagement.addClient(CL_list, keyboard);
						 break;
						 
					 case 2:
						 do {
						 System.out.println("Which client would you like to edit?");
						 
						 // Call the list clients method
						 length = ClientManagement.listClients(CL_list);
						 
						 System.out.print("\nPlease enter your choice > ");
						 choice_3 = keyboard.nextInt();
						 
						 if (choice_3 > length ||choice_3<0) {
							 System.out.println("Please enter a valid number!\n");
							 continue;
						 }
							 
						 // Call the update client method
						 ClientManagement.updateClient(CL_list, choice_3 - 1, keyboard);
						 break;
						 
						 }while (length<choice_3||choice_3<0);
						 break;
						 
					 case 3:
						 do {
						 System.out.println("Please pick a client to remove: ");
						 
						 // Call the list clients method
						 length = ClientManagement.listClients(CL_list);
						 
						 System.out.print("\nPlease enter your choice > ");
						 choice_3 = keyboard.nextInt();
						 
						 if (choice_3 > length ||choice_3<0)
							 continue;
						 
						 // Call a client to remove
						 ClientManagement.removeClient(CL_list, choice_3);
						 
						 System.out.println("Client removed.");

						 }while (length<choice_3||choice_3<0);
					
						 break;
						 
					 case 4:
						 break;
						 
					}
				
				} while (choice_2 != 4);
				
				break;
				
			case 3:  // Leasing Operations
			    // Merge your vehicle arrays:
			    Vehicles.Vehicle[] allVehicles = mergeVehicleArrays(ET_list, DT_list, EC_list, GC_list);
			    
			    int leaseChoice;
			    do {
			        System.out.print("\nLeasing Operations:"
			            + "\n  1. Lease a vehicle to a client"
			            + "\n  2. Return a vehicle from a client"
			            + "\n  3. Show all vehicles leased by a client"
			            + "\n  4. Show all leased vehicles (by all clients)"
			            + "\n  5. Return to home page"
			            + "\nEnter your choice: ");
			        leaseChoice = keyboard.nextInt();
			        keyboard.nextLine(); 
			        switch (leaseChoice) {
			            case 1:
			            	// Call the leaseVehicle method
			                LeasingOperations.leaseVehicle(CL_list, allVehicles, keyboard);
			                break;
			            case 2:
			            	// Call the return vehicle method
			                LeasingOperations.returnVehicle(CL_list, allVehicles, keyboard);
			                break;
			            case 3:
			            	// Call the show leased vehicles by client
			                LeasingOperations.showLeasedVehiclesByClient(CL_list, keyboard);
			                break;
			            case 4:
			            	// Call the show all leased Vehicles
			                LeasingOperations.showAllLeasedVehicles();
			                break;
			            case 5:
			                System.out.println("Returning to home page.");
			                break;
			            default:
			                System.	out.println("Invalid choice! (1-5)");
			        }
			    } while (leaseChoice != 5);
			    break;
					
			case 4:
				do {
					System.out.print("\nPlease select one of the following options: "+
							"\n  1.Display the diesel truck with the largest capacity"+
							"\n  2.Display the electric truck with the largest capacity"+
							"\n  3.Display the largest diesel/electric truck with the largest capacity"+
							"\n  4.Create a copy of the electric cars array"+
							"\n  5.Return home" +
							"\nPlease enter your choice > ");
					
                    choice_2 = keyboard.nextInt();
					
					if (choice_2>3||choice_2<1)
					System.out.println("Please enter a valid number! (1-5)");
					
					switch (choice_2) {
					
					case 1: 
						// Call the largest diesel truck.
					    VehicleManagement.getLargestDieselTruck(DT_list);
						break;
						
					case 2:
						// Call the largest electric truck.
						VehicleManagement.getLargestElectricTruck(ET_list);
						break;
					
						
					case 3:
						// Call the largest general truck.
						VehicleManagement.getLargestTruck(DT_list, ET_list);
						break;			
						
					case 4:
						// Call the copy electric cars array method
						VehicleManagement.copyVehicles(EC_list);
						break;
						
					case 5:
						break;
					}
				
				} while (choice_2 != 5);
				
				break;
				
			}
			
		

		} while (choice != 5);

		System.out.println("Program has been terminated.\nGoodbye!");
		keyboard.close();

	}
  }
}
