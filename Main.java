package PrelimProject;

import java.util.*;

public class Main {

	public static void main(String[] args) {
		ArrayList<Toy> toys = new ArrayList();
		
		Scanner sc = new Scanner (System.in);
		
		int choice = 0;
		
		do {
			System.out.println("\n========== MENU ==========");
			System.out.println("1. Add a Toy");
			System.out.println("2. Remove a Toy");
			System.out.println("3. Search for A Toy");
			System.out.println("4. Display (with filter)");
			System.out.println("5. Search and Display (Interactive Features)");
			System.out.println("6. Exit");
			System.out.print("Enter your choice: ");
			choice = sc.nextInt();
			sc.nextLine();

			switch(choice){
				case 1:
			    System.out.println("\n---- ADD TOY ----");

			    int id;
			    boolean unique;

			    do {
			        System.out.print("Enter Unique ID: ");
			        id = sc.nextInt();
			        sc.nextLine();
			        unique = true;

			        for (int i = 0; i < toys.size(); i++) {
			            if (toys.get(i).getId() == id) {
			                System.out.println("ID already exists. Try again.");
			                unique = false;
			                break;
			            }
			        }
			    } while (!unique);

			    System.out.print("Enter Name: ");
			    String name = sc.nextLine();

			    String condition;
			    do {
			        System.out.print("Enter Condition (New, Used, Refurbished): ");
			        condition = sc.nextLine();

			        if (!condition.equalsIgnoreCase("New") &&
			            !condition.equalsIgnoreCase("Used") &&
			            !condition.equalsIgnoreCase("Refurbished")) {
			            System.out.println("Invalid condition. Try again.");
			        }
			    } while (!condition.equalsIgnoreCase("New") &&
			             !condition.equalsIgnoreCase("Used") &&
			             !condition.equalsIgnoreCase("Refurbished"));

			    System.out.print("Enter Manufacturer: ");
			    String manufacturer = sc.nextLine();

			    System.out.print("Enter Size (e.g. 10x10x5 cm): ");
			    String size = sc.nextLine();

			    System.out.print("Enter Weight (grams): ");
			    double weight = sc.nextDouble();
			    sc.nextLine();

			    System.out.print("Battery Operated? (yes/no): ");
			    boolean battery = sc.nextLine().equalsIgnoreCase("yes");

			    System.out.print("Has Sound Features? (yes/no): ");
			    boolean sound = sc.nextLine().equalsIgnoreCase("yes");

			    System.out.print("Has Voice Recognition? (yes/no): ");
			    boolean voice = sc.nextLine().equalsIgnoreCase("yes");

			    System.out.print("Has Touch Sensitivity? (yes/no): ");
			    boolean touch = sc.nextLine().equalsIgnoreCase("yes");

			    Toy newToy = new Toy(id, name, condition, manufacturer, size, weight, sound, battery, voice, touch);
					
			    toys.add(newToy);
			    System.out.println("Toy added successfully!");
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
				case 4: //display toys with filter
				System.out.println("\n---- DISPLAY TOYS WITH FILTER ----");
				System.out.println("1. New");
				System.out.println("2. Used");
				System.out.println("3. Refurbished");
				System.out.println("4. All");
				System.out.print("Enter your choice: ");
				

				int filterChoice = sc.nextInt();
				sc.nextLine();

				String filterCondition = "";

				if (filterChoice == 1) {
					filterCondition = "New";
				} else if (filterChoice == 2) {
					filterCondition = "Used";
				} else if (filterChoice == 3) {
					filterCondition = "Refurbished";
				} else if (filterChoice == 4) {
					filterCondition = "All";
				} else {
					System.out.println("Invalid choice. Please try again.");
					break;
				}

				boolean conditionFound = false;

				System.out.println("\n---- " + filterCondition.toUpperCase() + " TOYS ----");

				for (int i = 0; i < toys.size(); i++) {
					if (filterCondition.equals("All") ||
						toys.get(i).getCondition().equalsIgnoreCase(filterCondition)) {
						toys.get(i).toyDisplay();
						conditionFound = true;
					}
				}

				if (!conditionFound) {
					System.out.println("No toys found with this condition.");
				}

				break;
				case 5:
					System.out.println("1. Search by ID");
					System.out.println("2. Search by Interactive Feature");
					System.out.print("Enter your choice: ");
					int searchType = sc.nextInt();
					sc.nextLine();

					if (searchType == 2) {
						System.out.println("1. Voice Recognition");
						System.out.println("2. Touch Sensitivity");
						System.out.print("Enter your choice: ");
						int featureChoice = sc.nextInt();
						sc.nextLine();

						boolean featureFound = false;
						for (int i = 0; i < toys.size(); i++) {
							boolean hasFeature;
							if (featureChoice == 1) {
								hasFeature = toys.get(i).getVoiceRecognition();
							} else {
								hasFeature = toys.get(i).getTouchSensitivity();
							}
							if (hasFeature) {
								toys.get(i).toyDisplay();
								featureFound = true;
							}
						}
						if (!featureFound) {
							System.out.println("No toys found with this feature.");
						}
						break;
					}

					System.out.print("Enter Toy ID to search: ");
				    int searchId = sc.nextInt();
				    sc.nextLine();

				    boolean toyFound = false;

				    for (int i = 0; i < toys.size(); i++) {
				        if (toys.get(i).getId() == searchId) {
				            toys.get(i).toyDisplay();
				            toyFound = true;;
				            break;
				        }
				    }
				    if (!toyFound) {
				        System.out.println("Toy not found.");
				    }
				    break;
				case 6:
					    System.out.println("Successfully exited the program.");
					break;
				default:
					System.out.println("Invalid choice. Please try again.");
					break;
			}
			
		} while (choice != 6);
		sc.close();
	}
}
