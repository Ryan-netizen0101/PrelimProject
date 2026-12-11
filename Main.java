package PrelimProject;

import java.util.*;

public class Main {

	public static void main(String[] args) {
		ArrayList<Toy> toys = new ArrayList();
		
		Scanner sc = new Scanner (System.in);
		
		int choice = 0;
		
		do {
			System.out.println("\n========== MENU ==========");
			System.out.println("1. Add");
			System.out.println("2. Remove");
			System.out.println("3. Search");
			System.out.println("4. Display (with filter)");
			System.out.println("5. Search and Display (Interactive Features)");
			System.out.println("6. Exit");
			System.out.print("Enter your choice: ");
			choice = sc.nextInt();
			sc.nextLine();

			switch(choice){
				case 1:
					break;
				case 2:
					// Remove a toy by ID
					System.out.print("Enter unique ID to remove: ");
					int removeId = sc.nextInt();
					sc.nextLine();

					boolean removed = false;
					for (int i = 0; i < toys.size(); i++) {
						if (toys.get(i).getId() == removeId) {
							toys.remove(i);
							removed = true;
							break;
						}
					}
					if (removed) {
						System.out.println("Toy removed successfully!");
					} else {
						System.out.println("Toy not found.");
					}
					break;
				case 3:
					// Search a toy by name
					System.out.print("Enter name to search: ");
					String searchName = sc.nextLine();
	
					boolean found = false;
					for (int i = 0; i < toys.size(); i++) {
						if (toys.get(i).getName().equalsIgnoreCase(searchName)) {
							toys.get(i).toyDisplay();
							found = true;
						}
					}
					if (!found) {
						System.out.println("Toy not found.");
					}
					break;
				case 4:
					  System.out.println("\n==== Display Toys ====");

					    for (int i = 0; i < toys.size(); i++) {
					        toys.get(i).toyDisplay();
					    }
					break;
				case 5:
					System.out.print("Enter Toy ID to search: ");
				    int searchId = sc.nextInt();
				    sc.nextLine();

				    boolean toyFound = false;

				    for (int i = 0; i < toys.size(); i++) {
				        if (toys.get(i).getId() == searchId) {
				            toys.get(i).toyDisplay();
				            found = true;
				            break;
				        }
				    }
				    if (!toyFound) {
				        System.out.println("Toy not found.");
				    }
				    break;
				case 6:
					System.out.println("Exiting...");
					break;
				default:
					System.out.println("Invalid choice. Please try again.");
					break;
			}
			
		} while (choice != 6);
	}
}
