package java_Networking_Search_Exercise;

import java.util.Scanner;

public class Binary_Search {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Sorted array of port numbers
        int[] ports = {
                21, 22, 25, 53, 80,
                110, 143, 443, 3306
        };

        // Ask user to enter port number
        System.out.print("Enter port number: ");
        int searchPort = input.nextInt();

        int low = 0;
        int high = ports.length - 1;

        boolean found = false;

        // Binary Search
        while (low <= high) {

            int mid = (low + high) / 2;

            if (ports[mid] == searchPort) {

                System.out.println("\nPort found!");
                System.out.println("Port Number: " + searchPort);
                System.out.println("Position: " + (mid + 1));

                found = true;
                break;
            }

            else if (searchPort > ports[mid]) {

                low = mid + 1;
            }

            else {

                high = mid - 1;
            }
        }

        // If port number does not exist
        if (!found) {
            System.out.println("Port not found");
        }

        input.close();
    }
}