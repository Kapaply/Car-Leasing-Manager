// ----------------------------------------------------------------------
// COMP 249 ASSIGNMENT 1 
// Written by: Ryan Medlej (40199472) && Roman Stikhin (40292040)
// ----------------------------------------------------------------------
package Clients;

// Import scanner to detect user input
import java.util.Scanner;

public class ClientManagement {

	// The add a client method
	public static void addClient(Client[] CL_list, Scanner keyboard) {
	    System.out.print("Please enter the client ID: ");
	    String clientID = keyboard.nextLine();

	    System.out.print("Please enter the client name: ");
	    String name = keyboard.nextLine();

	    System.out.print("Please enter the client phone number: ");
	    int phoneNumber = keyboard.nextInt();
	    keyboard.nextLine(); // Consume the newline

	    System.out.print("Please enter the client's email: ");
	    String email = keyboard.nextLine();

	    for (int i = 0; i < CL_list.length; i++) {
	        if (CL_list[i] == null) {
	            CL_list[i] = new Client(clientID, name, phoneNumber, email);
	            System.out.println("Client added successfully!");
	            return; // Exit after adding a client
	        }
	    }

	    System.out.println("Client list is full! Cannot add more clients.");
	}
	
	// Remove a client by making shift each element in the array to the left (starting at the user input)
	public static void removeClient(Client [] clients, int choice) {
		 for (int i = choice - 1; i < clients.length - 1; i++) {
             clients[i] = clients[i + 1];
         }
         clients[clients.length - 1] = null;

	}
	
	// List all clients
	public static int listClients(Client[] clients) {
	    int length = 0;
	    boolean hasClients = false; // Track if there's at least one client

	    for (int i = 0; i < clients.length; i++) {
	        if (clients[i] != null) {
	            hasClients = true;
	            System.out.println("\nClient #" + (i + 1));            
	            System.out.println(clients[i]); // Print the actual client info
	            length++;
	        }
	        else 
	        	break;
	    }

	    if (!hasClients) {
	        System.out.println("There are no clients!");
	    }

	    return length;
	}
		
	// Update client method
	public static void updateClient(Client[] clients, int index, Scanner keyboard) {
        if (index < 0 || index >= clients.length || clients[index] == null) {
            System.out.println("Please enter a valid number!");
            return;
        }

        int choice;
        do {
            System.out.print("\nWhat would you like to update? " +
                    "\n  1. The client ID" +
                    "\n  2. Client name" +
                    "\n  3. Phone number" +
                    "\n  4. Email" +
                    "\n  5. Go back\n" +
                    "\nPlease enter your choice > ");
            choice = keyboard.nextInt();
            keyboard.nextLine(); // Consume newline

            if (choice < 1 || choice > 5) {
                System.out.println("Please enter a valid number.");
            }
        } while (choice < 1 || choice > 5);

        switch (choice) {
            case 1:
                System.out.print("Please enter the new client ID: ");
                String newClientID = keyboard.nextLine();
                clients[index].setClientID(newClientID);
                break;
            case 2:
                System.out.print("Please enter the new name: ");
                String newName = keyboard.nextLine();
                clients[index].setName(newName);
                break;
            case 3:
                System.out.print("Please enter the new phone number: ");
                long newPhoneNumber = keyboard.nextLong();
                clients[index].setPhoneNumber(newPhoneNumber);
                break;
            case 4:
                System.out.print("Please enter the new email: ");
                String newEmail = keyboard.nextLine();
                clients[index].setEmail(newEmail);
                break;
            case 5:
            	System.out.println("Returning to the previous menu.");
                break;
           
            	
        }
        if (choice!=5)
        	System.out.println("Updated successfully.\n");
	
}
}
