// ----------------------------------------------------------------------
// COMP 249 ASSIGNMENT 1 
// Written by: Ryan Medlej (40199472) && Roman Stikhin (40292040)
// ----------------------------------------------------------------------
package Clients;


import Vehicles.*;
import java.util.Scanner;

public class LeasingOperations {
    // Initialize the variables
	// Fixed-size array for lease records 
    private static LeaseRecord[] leases = new LeaseRecord[50000];
    private static int leaseCount = 0;
    
    // Helper method: Check if a vehicle is already leased
    private static boolean isVehicleLeased(Vehicle vehicle) {
        for (int i = 0; i < leaseCount; i++) {
            if (leases[i].getVehicle().getPlateNumber().equals(vehicle.getPlateNumber())) {
                return true;
            }
        }
        return false;
    }
    
    // Lease a vehicle to a client.
    // Find the client by clientID and the vehicle by its plate number.
    public static void leaseVehicle(Client[] clientList, Vehicle[] allVehicles, Scanner keyboard) {
        System.out.print("Enter client ID: ");
        String clientID = keyboard.nextLine();
        Client client = null;
        for (int i = 0; i < clientList.length; i++) {
            if (clientList[i] != null && clientList[i].getClientID().equals(clientID)) {
                client = clientList[i];
                break;
            }
        }
        if (client == null) {
            System.out.println("Client not found.");
            return;
        }
        
        System.out.print("Enter vehicle plate number: ");
        String plate = keyboard.nextLine();
        Vehicle vehicle = null;
        for (int i = 0; i < allVehicles.length; i++) {
            if (allVehicles[i] != null && allVehicles[i].getPlateNumber().equals(plate)) {
                vehicle = allVehicles[i];
                break;
            }
        }
        if (vehicle == null) {
            System.out.println("Vehicle not found.");
            return;
        }
        
        // Check if the vehicle is already leased by using the helper method
        if (isVehicleLeased(vehicle)) {
            System.out.println("This vehicle is already leased.");
            return;
        }
        
        if (leaseCount < leases.length) {
            leases[leaseCount++] = new LeaseRecord(client, vehicle);
            System.out.println("Vehicle leased successfully.");
        } else {
            System.out.println("Lease records are full.");
        }
    }
    
    // Return a vehicle from a client.
    public static void returnVehicle(Client[] clientList, Vehicle[] allVehicles, Scanner keyboard) {
        System.out.print("Enter client ID: ");
        String clientID = keyboard.nextLine();
        System.out.print("Enter vehicle plate number to return: ");
        String plate = keyboard.nextLine();
        
        boolean found = false;
        for (int i = 0; i < leaseCount; i++) {
            if (leases[i].getClient().getClientID().equals(clientID) &&
                leases[i].getVehicle().getPlateNumber().equals(plate)) {
                // Remove the lease record by shifting array elements
                for (int j = i; j < leaseCount - 1; j++) {
                    leases[j] = leases[j + 1];
                }
                leases[--leaseCount] = null;
                found = true;
                System.out.println("Vehicle returned successfully.");
                break;
            }
        }
        if (!found) {
            System.out.println("No lease record found for this client and vehicle.");
        }
    }
    
    // Show all vehicles leased by a client.
    public static void showLeasedVehiclesByClient(Client[] clientList, Scanner keyboard) {
        System.out.print("Enter client ID: ");
        String clientID = keyboard.nextLine();
        
        // Look up the client in the client list.
        Client selectedClient = null;
        for (int i = 0; i < clientList.length; i++) {
            if (clientList[i] != null && clientList[i].getClientID().equals(clientID)) {
                selectedClient = clientList[i];
                break;
            }
        }
        
        if (selectedClient == null) {
            System.out.println("Client not found.");
            return;
        }
        
        System.out.println("==================================================");
        System.out.println("Vehicles leased by client " + selectedClient.getName() 
                + " (Client ID: " + selectedClient.getClientID() + "):");
        
        boolean found = false;
        
        for (int i = 0; i < leaseCount; i++) {
            if (leases[i].getClient().getClientID().equals(clientID)) {
                System.out.println(leases[i].getVehicle());
                found = true;
            }
        }
        if (!found) {
            System.out.println("This client has no leased vehicles.");
        }
    }
    
    // Show all leased vehicles (by all clients).
    public static void showAllLeasedVehicles() {
        if (leaseCount == 0) {
            System.out.println("No vehicles are currently leased.");
            return;
        }
        else {
        System.out.println("All leased vehicles:");
        for (int i = 0; i < leaseCount; i++) {
            System.out.println(leases[i].getClient().getName()+" (Client ID: " + leases[i].getClient().getClientID() + ") is leasing:"+leases[i].getVehicle().getPlateNumber());}
        }
    }
   
}
