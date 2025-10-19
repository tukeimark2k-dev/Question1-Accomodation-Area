
package vu.spekeapartments;
import java.util.Scanner;

public class SpekeApartments {
    // Gym Area class
    static class GymArea {
        private final String areaName = "Gym";
        private int occupants = 0;
        private boolean light1 = false;
        private boolean light2 = false;
        private boolean light3 = false;
        
        public void addOccupants(int n) {
            occupants += n;
            System.out.println(n + " occupant(s) added to Gym. Total: " + occupants);
        }
        
        public void removeOccupants(int n) {
            if (n > occupants) {
                System.out.println("Cannot remove " + n + " occupants. Only " + occupants + " present.");
            } else {
                occupants -= n;
                System.out.println(n + " occupant(s) removed from Gym. Total: " + occupants);
            }
        }
        
        public void switchLight(int lightNum, boolean on) {
            String status = on ? "ON" : "OFF";
            switch (lightNum) {
                case 1 -> {
                    light1 = on;
                    System.out.println("Gym Light 1 switched " + status);
                }
                case 2 -> {
                    light2 = on;
                    System.out.println("Gym Light 2 switched " + status);
                }
                case 3 -> {
                    light3 = on;
                    System.out.println("Gym Light 3 switched " + status);
                }
            }
        }
        
        public void reportStatus() {
            System.out.println("\n--- Gym Area Status ---");
            System.out.println("Area: " + areaName);
            System.out.println("Occupants: " + occupants);
            System.out.println("Light 1: " + (light1 ? "ON" : "OFF"));
            System.out.println("Light 2: " + (light2 ? "ON" : "OFF"));
            System.out.println("Light 3: " + (light3 ? "ON" : "OFF"));
            System.out.println("-----------------------");
        }
    }
    
    // Swimming Area class
    static class SwimmingArea {
        private final String areaName = "Swimming Pool";
        private int occupants = 0;
        private boolean light1 = false;
        private boolean light2 = false;
        private boolean light3 = false;
        
        public void addOccupants(int n) {
            occupants += n;
            System.out.println(n + " occupant(s) added to Swimming Pool. Total: " + occupants);
        }
        
        public void removeOccupants(int n) {
            if (n > occupants) {
                System.out.println("Cannot remove " + n + " occupants. Only " + occupants + " present.");
            } else {
                occupants -= n;
                System.out.println(n + " occupant(s) removed from Swimming Pool. Total: " + occupants);
            }
        }
        
        public void switchLight(int lightNum, boolean on) {
            String status = on ? "ON" : "OFF";
            switch (lightNum) {
                case 1 -> {
                    light1 = on;
                    System.out.println("Swimming Pool Light 1 switched " + status);
                }
                case 2 -> {
                    light2 = on;
                    System.out.println("Swimming Pool Light 2 switched " + status);
                }
                case 3 -> {
                    light3 = on;
                    System.out.println("Swimming Pool Light 3 switched " + status);
                }
            }
        }
        
        public void reportStatus() {
            System.out.println("\n--- Swimming Area Status ---");
            System.out.println("Area: " + areaName);
            System.out.println("Occupants: " + occupants);
            System.out.println("Light 1: " + (light1 ? "ON" : "OFF"));
            System.out.println("Light 2: " + (light2 ? "ON" : "OFF"));
            System.out.println("Light 3: " + (light3 ? "ON" : "OFF"));
            System.out.println("----------------------------");
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GymArea gym = new GymArea();
        SwimmingArea swimmingPool = new SwimmingArea();
        
        // Default active area is Gym
        Object activeArea = gym;
        String activeAreaName = "Gym";
        
        System.out.println("=== SPEKE APARTMENTS - ACCOMMODATION AREA MANAGEMENT ===");
        System.out.println("Welcome to the Accommodation Area Control System!");
        
        char choice = 0;
        do {
            // Display main menu
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("Active Area: " + activeAreaName);
            System.out.println("S - Select active area (G = Gym, P = Swimming)");
            System.out.println("W - Add occupants to active area");
            System.out.println("X - Remove occupants from active area");
            System.out.println("Y - Switch ON a light in active area");
            System.out.println("Z - Switch OFF a light in active area");
            System.out.println("R - Report status of active area");
            System.out.println("Q - Quit the program");
            System.out.print("Choose an option: ");
            
            String input = scanner.next().toUpperCase();
            if (input.isEmpty()) {
                System.out.println("Please enter a valid option!");
                continue;
            }
            choice = input.charAt(0);
            
            switch (choice) {
                case 'S' -> {
                    // Select active area
                    System.out.print("Select area (G for Gym, P for Swimming): ");
                    char areaChoice = scanner.next().toUpperCase().charAt(0);
                switch (areaChoice) {
                    case 'G' -> {
                        activeArea = gym;
                        activeAreaName = "Gym";
                        System.out.println("Active area changed to: Gym");
                    }
                    case 'P' -> {
                        activeArea = swimmingPool;
                        activeAreaName = "Swimming Pool";
                        System.out.println("Active area changed to: Swimming Pool");
                    }
                    default -> System.out.println("Invalid choice! Please enter G or P.");
                }
                }
                    
                case 'W' -> {
                    // Add occupants
                    System.out.print("Enter number of occupants to add: ");
                    if (scanner.hasNextInt()) {
                        int n = scanner.nextInt();
                        if (n > 0) {
                            if (activeArea instanceof GymArea gymArea) {
                                gymArea.addOccupants(n);
                            } else {
                                ((SwimmingArea) activeArea).addOccupants(n);
                            }
                        } else {
                            System.out.println("Please enter a positive number!");
                        }
                    } else {
                        System.out.println("Invalid input! Please enter an integer.");
                        scanner.next(); // Clear invalid input
                    }
                }
                    
                case 'X' -> {
                    // Remove occupants
                    System.out.print("Enter number of occupants to remove: ");
                    if (scanner.hasNextInt()) {
                        int n = scanner.nextInt();
                        if (n > 0) {
                            if (activeArea instanceof GymArea gymArea) {
                                gymArea.removeOccupants(n);
                            } else {
                                ((SwimmingArea) activeArea).removeOccupants(n);
                            }
                        } else {
                            System.out.println("Please enter a positive number!");
                        }
                    } else {
                        System.out.println("Invalid input! Please enter an integer.");
                        scanner.next(); // Clear invalid input
                    }
                }
                    
                case 'Y' -> {
                    // Switch ON light
                    System.out.print("Enter light number to switch ON (1, 2, or 3): ");
                    if (scanner.hasNextInt()) {
                        int lightNum = scanner.nextInt();
                        if (lightNum >= 1 && lightNum <= 3) {
                            if (activeArea instanceof GymArea gymArea) {
                                gymArea.switchLight(lightNum, true);
                            } else {
                                ((SwimmingArea) activeArea).switchLight(lightNum, true);
                            }
                        } else {
                            System.out.println("Invalid light number! Please enter 1, 2, or 3.");
                        }
                    } else {
                        System.out.println("Invalid input! Please enter 1, 2, or 3.");
                        scanner.next(); // Clear invalid input
                    }
                }
                    
                case 'Z' -> {
                    // Switch OFF light
                    System.out.print("Enter light number to switch OFF (1, 2, or 3): ");
                    if (scanner.hasNextInt()) {
                        int lightNum = scanner.nextInt();
                        if (lightNum >= 1 && lightNum <= 3) {
                            if (activeArea instanceof GymArea gymArea) {
                                gymArea.switchLight(lightNum, false);
                            } else {
                                ((SwimmingArea) activeArea).switchLight(lightNum, false);
                            }
                        } else {
                            System.out.println("Invalid light number! Please enter 1, 2, or 3.");
                        }
                    } else {
                        System.out.println("Invalid input! Please enter 1, 2, or 3.");
                        scanner.next(); // Clear invalid input
                    }
                }
                    
                case 'R' -> {
                    // Report status
                    if (activeArea instanceof GymArea gymArea) {
                        gymArea.reportStatus();
                    } else {
                        ((SwimmingArea) activeArea).reportStatus();
                    }
                }
                    
                case 'Q' -> {
                    // Quit
                    System.out.println("Thank you for using Speke Apartments Management System!");
                    System.out.println("Goodbye!");
                }
                    
                default -> System.out.println("Invalid option! Please choose from the menu options.");
            }
            
        } while (choice != 'Q');
        
        scanner.close();
    }
}



