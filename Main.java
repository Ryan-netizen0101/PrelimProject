package PrelimProject;

import java.util.*;

public class Main {

	public static void main(String[] args) {
		ArrayList<Toy> toys = new ArrayList<>();
		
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
			
			boolean checkMenu = false;
			while(!checkMenu) {
				System.out.print("Enter your choice: ");
				
			try {
				choice = Integer.parseInt(sc.nextLine().trim());
				checkMenu = true;
			} catch (NumberFormatException e) {
				System.out.println("Please enter a number in the list...");
			}
		}
			switch(choice){
			case 1: {
				System.out.println("\n---- ADD TOY ----");

				// Unique ID
				int id = 0;
				boolean idIsOk = false;
				while (!idIsOk) {
					System.out.print("Enter Unique ID: ");
					try {
						id = Integer.parseInt(sc.nextLine().trim());
						if (id <= 0) {
							System.out.println("Value must be greater than 0.");
						} else {
							idIsOk = true;
							for (int i = 0; i < toys.size(); i++) {
								if (toys.get(i).getId() == id) {
									System.out.println("ID already exists. Try again.");
									idIsOk = false;
									break;
								}
							}
						}
					} catch (NumberFormatException e) {
						System.out.println("Please enter a valid whole number.");
					}
				}

			    System.out.print("Enter Name: ");
			    String name = sc.nextLine();

			    String condition;
			    do {
			        System.out.print("Enter Condition (New, Used, Refurbished): ");
			        condition = sc.nextLine().trim();

			        if (!condition.equalsIgnoreCase("New") &&
			            !condition.equalsIgnoreCase("Used") &&
			            !condition.equalsIgnoreCase("Refurbished")) {
			            System.out.println("Invalid condition. Try again.");
			        }
			    } while (!condition.equalsIgnoreCase("New") &&
			             !condition.equalsIgnoreCase("Used") &&
			             !condition.equalsIgnoreCase("Refurbished"));

			    // make the condition look the same no matter how it was typed
			    if (condition.equalsIgnoreCase("New")) {
			        condition = "New";
			    } else if (condition.equalsIgnoreCase("Used")) {
			        condition = "Used";
			    } else {
			        condition = "Refurbished";
			    }

			    System.out.print("Enter Manufacturer: ");
			    String manufacturer = sc.nextLine();

			    System.out.print("Enter Size (e.g. 10x10x5 cm): ");
			    String size = sc.nextLine();

			    double weight = 0;
			    boolean weightIsOk = false;
			    while (!weightIsOk) {
			        System.out.print("Enter Weight (grams): ");
			        try {
			            weight = Double.parseDouble(sc.nextLine().trim());
			            if (weight <= 0) {
			                System.out.println("Value must be greater than 0.");
			            } else {
			                weightIsOk = true;
			            }
			        } catch (NumberFormatException e) {
			            System.out.println("Please enter a valid number.");
			        }
			    }

			    String answer = "";
			    boolean answerIsOk = false;

			    boolean battery = false;
			    while (!answerIsOk) {
			        System.out.print("Battery Operated? (yes/no): ");
			        answer = sc.nextLine().trim();
			        if (answer.equalsIgnoreCase("yes")) {
			            battery = true;
			            answerIsOk = true;
			        } else if (answer.equalsIgnoreCase("no")) {
			            battery = false;
			            answerIsOk = true;
			        } else {
			            System.out.println("Please enter yes or no.");
			        }
			    }

			    answerIsOk = false;
			    boolean sound = false;
			    while (!answerIsOk) {
			        System.out.print("Has Sound Features? (yes/no): ");
			        answer = sc.nextLine().trim();
			        if (answer.equalsIgnoreCase("yes")) {
			            sound = true;
			            answerIsOk = true;
			        } else if (answer.equalsIgnoreCase("no")) {
			            sound = false;
			            answerIsOk = true;
			        } else {
			            System.out.println("Please enter yes or no.");
			        }
			    }

			    answerIsOk = false;
			    boolean voice = false;
			    while (!answerIsOk) {
			        System.out.print("Has Voice Recognition? (yes/no): ");
			        answer = sc.nextLine().trim();
			        if (answer.equalsIgnoreCase("yes")) {
			            voice = true;
			            answerIsOk = true;
			        } else if (answer.equalsIgnoreCase("no")) {
			            voice = false;
			            answerIsOk = true;
			        } else {
			            System.out.println("Please enter yes or no.");
			        }
			    }

			    answerIsOk = false;
			    boolean touch = false;
			    while (!answerIsOk) {
			        System.out.print("Has Touch Sensitivity? (yes/no): ");
			        answer = sc.nextLine().trim();
			        if (answer.equalsIgnoreCase("yes")) {
			            touch = true;
			            answerIsOk = true;
			        } else if (answer.equalsIgnoreCase("no")) {
			            touch = false;
			            answerIsOk = true;
			        } else {
			            System.out.println("Please enter yes or no.");
			        }
			    }

			    Toy newToy = new Toy(id, name, condition, manufacturer, size, weight, sound, battery, voice, touch);
					
			    toys.add(newToy);
			    System.out.println("Toy added successfully!");
			    break;
			}

			case 2: {
				// Remove a toy by ID
				int removeId = 0;
				boolean removeIdIsOk = false;
				while (!removeIdIsOk) {
					System.out.print("Enter unique ID to remove: ");
					try {
						removeId = Integer.parseInt(sc.nextLine().trim());
						removeIdIsOk = true;
					} catch (NumberFormatException e) {
						System.out.println("Please enter a valid whole number.");
					}
				}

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
			}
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

				int filterChoice = 0;
				boolean filterIsOk = false;
				while (!filterIsOk) {
					System.out.print("Enter your choice: ");
					try {
						filterChoice = Integer.parseInt(sc.nextLine().trim());
						filterIsOk = true;
					} catch (NumberFormatException e) {
						System.out.println("Please enter a valid whole number.");
					}
				}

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

					int searchType = 0;
					boolean searchTypeIsOk = false;
					while (!searchTypeIsOk) {
						System.out.print("Enter your choice: ");
						try {
							searchType = Integer.parseInt(sc.nextLine().trim());
							searchTypeIsOk = true;
						} catch (NumberFormatException e) {
							System.out.println("Please enter a valid whole number.");
						}
					}

					if (searchType != 1 && searchType != 2) {
						System.out.println("Invalid choice. Please try again.");
						break;
					}

					if (searchType == 2) {
						System.out.println("1. Voice Recognition");
						System.out.println("2. Touch Sensitivity");

						int featureChoice = 0;
						boolean featureIsOk = false;
						while (!featureIsOk) {
							System.out.print("Enter your choice: ");
							try {
								featureChoice = Integer.parseInt(sc.nextLine().trim());
								featureIsOk = true;
							} catch (NumberFormatException e) {
								System.out.println("Please enter a valid whole number.");
							}
						}

						if (featureChoice != 1 && featureChoice != 2) {
							System.out.println("Invalid choice. Please try again.");
							break;
						}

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

					int searchId = 0;
					boolean searchIdIsOk = false;
					while (!searchIdIsOk) {
						System.out.print("Enter Toy ID to search: ");
						try {
							searchId = Integer.parseInt(sc.nextLine().trim());
							searchIdIsOk = true;
						} catch (NumberFormatException e) {
							System.out.println("Please enter a valid whole number.");
						}
					}

				    boolean toyFound = false;

				    for (int i = 0; i < toys.size(); i++) {
				        if (toys.get(i).getId() == searchId) {
				            toys.get(i).toyDisplay();
				            toyFound = true;
				            break;
				        }
				    }
				    if (!toyFound) {
				        System.out.println("Toy not found.");
				    }
				    break;
				case 6:
					System.out.println("Exiting...");
					try {
						Thread.sleep(2000);
					} catch (InterruptedException e) {
						Thread.currentThread().interrupt();
					}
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
