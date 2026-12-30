package java_Networking_Search_Exercise;

import java.util.Scanner;

public class Linear_Search {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Array of IP addresses
        String[] ipAddresses = {
                "192.168.1.15",
                "192.168.1.10",
                "192.168.1.25",
                "192.168.1.12",
                "192.168.1.20"
        };

        // Ask user to enter IP address
        System.out.print("Enter IP address: ");
        String searchIP = input.nextLine();

        boolean found = false;

        // Linear Search
        for (int i = 0; i < ipAddresses.length; i++) {

            if (ipAddresses[i].equals(searchIP)) {

                System.out.println("\nDevice found!");
                System.out.println("IP Address: " + searchIP);
                System.out.println("Position: " + (i + 1));

                found = true;
                break;
            }
        }

        // If IP address does not exist
        if (!found) {
            System.out.println("Device not found in the network");
        }

        input.close();
    }
}