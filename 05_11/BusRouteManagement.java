import java.util.InputMismatchException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

public class BusRouteManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> busStops = new LinkedList<>();
        int choice = 0;
        String stopName;
        int position;

        do {
            System.out.println("\n===== BUS ROUTE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Bus Stop at Beginning");
            System.out.println("2. Add Bus Stop at End");
            System.out.println("3. Add Bus Stop at Specific Position");
            System.out.println("4. Remove Bus Stop by Name");
            System.out.println("5. Remove Bus Stop by Position");
            System.out.println("6. Search Bus Stop");
            System.out.println("7. Display Complete Route");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = sc.nextInt();
                sc.nextLine(); // Clear newline
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine(); // Clear invalid input
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter bus stop name: ");
                    stopName = sc.nextLine().trim();
                    busStops.addFirst(stopName);
                    System.out.println("Bus stop added at the beginning successfully.");
                    break;

                case 2:
                    System.out.print("Enter bus stop name: ");
                    stopName = sc.nextLine().trim();
                    busStops.addLast(stopName);
                    System.out.println("Bus stop added at the end successfully.");
                    break;

                case 3:
                    System.out.print("Enter bus stop name: ");
                    stopName = sc.nextLine().trim();
                    System.out.print("Enter position (1 to " + (busStops.size() + 1) + "): ");
                    try {
                        position = sc.nextInt();
                        sc.nextLine();
                        if (position >= 1 && position <= busStops.size() + 1) {
                            busStops.add(position - 1, stopName);
                            System.out.println("Bus stop added successfully at position " + position + ".");
                        } else {
                            System.out.println("Invalid position!");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid position! Please enter a number.");
                        sc.nextLine();
                    }
                    break;

                case 4:
                    System.out.print("Enter bus stop name to remove: ");
                    stopName = sc.nextLine().trim();
                    boolean removed = false;
                    Iterator<String> itr = busStops.iterator();
                    while (itr.hasNext()) {
                        if (itr.next().equalsIgnoreCase(stopName)) {
                            itr.remove();
                            removed = true;
                            break;
                        }
                    }
                    if (removed) {
                        System.out.println("Bus stop deleted successfully.");
                    } else {
                        System.out.println("Bus stop not found!");
                    }
                    break;

                case 5:
                    if (busStops.isEmpty()) {
                        System.out.println("Route is empty!");
                        break;
                    }
                    System.out.print("Enter position to remove (1 to " + busStops.size() + "): ");
                    try {
                        position = sc.nextInt();
                        sc.nextLine();
                        if (position >= 1 && position <= busStops.size()) {
                            String removedStop = busStops.remove(position - 1);
                            System.out.println(removedStop + " deleted successfully.");
                        } else {
                            System.out.println("Invalid position!");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid position! Please enter a number.");
                        sc.nextLine();
                    }
                    break;

                case 6:
                    System.out.print("Enter bus stop name to search: ");
                    stopName = sc.nextLine().trim();
                    int foundIndex = -1;
                    for (int i = 0; i < busStops.size(); i++) {
                        if (busStops.get(i).equalsIgnoreCase(stopName)) {
                            foundIndex = i;
                            break;
                        }
                    }
                    if (foundIndex != -1) {
                        System.out.println("Bus stop found at position: " + (foundIndex + 1));
                    } else {
                        System.out.println("Bus stop not found!");
                    }
                    break;

                case 7:
                    if (busStops.isEmpty()) {
                        System.out.println("No bus stops available in the route.");
                    } else {
                        System.out.println("\nComplete Bus Route:");
                        for (int i = 0; i < busStops.size(); i++) {
                            System.out.println((i + 1) + ". " + busStops.get(i));
                        }
                    }
                    break;

                case 8:
                    System.out.println("Exiting Bus Route Management System.");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 8);

        sc.close();
    }
}
