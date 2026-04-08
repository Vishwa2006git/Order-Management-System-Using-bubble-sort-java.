import java.util.Scanner;

/**
 * Main class - Entry point for the Order Management System
 * Demonstrates Bubble Sort algorithm for sorting and searching orders
 */
public class Main {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Create OrderManager with capacity of 100 orders
        OrderManager orderManager = new OrderManager(100);
        
        // Display welcome message
        displayWelcome();
        
        boolean running = true;
        
        while (running) {
            displayMenu();
            
            try {
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                
                System.out.println(); // Add spacing
                
                switch (choice) {
                    case 1:
                        orderManager.addOrder();
                        break;
                    
                    case 2:
                        orderManager.displayAllOrders();
                        break;
                    
                    case 3:
                        orderManager.sortByOrderId();
                        break;
                    
                    case 4:
                        orderManager.sortByAmount();
                        break;
                    
                    case 5:
                        orderManager.sortByCustomerName();
                        break;
                    
                    case 6:
                        orderManager.sortByDate();
                        break;
                    
                    case 7:
                        orderManager.searchOrderById();
                        break;
                    
                    case 8:
                        orderManager.searchOrdersByCustomerName();
                        break;
                    
                    case 9:
                        orderManager.searchOrdersByStatus();
                        break;
                    
                    case 10:
                        orderManager.updateOrder();
                        break;
                    
                    case 11:
                        orderManager.deleteOrder();
                        break;
                    
                    case 12:
                        orderManager.addSampleData();
                        break;
                    
                    case 13:
                        displayAbout();
                        break;
                    
                    case 0:
                        running = false;
                        displayGoodbye();
                        break;
                    
                    default:
                        System.out.println("✗ Invalid choice! Please enter a number between 0 and 13.");
                }
                
                if (running && choice != 0) {
                    pauseScreen(scanner);
                }
                
            } catch (Exception e) {
                System.out.println("\n✗ Invalid input! Please enter a valid number.");
                scanner.nextLine(); // Clear buffer
                pauseScreen(scanner);
            }
        }
        
        scanner.close();
    }
    
    /**
     * Display welcome message
     */
    private static void displayWelcome() {
        System.out.println("\n" + "═".repeat(60));
        System.out.println("║" + " ".repeat(58) + "║");
        System.out.println("║" + centerText("ORDER MANAGEMENT SYSTEM", 58) + "║");
        System.out.println("║" + centerText("Using Bubble Sort Algorithm", 58) + "║");
        System.out.println("║" + " ".repeat(58) + "║");
        System.out.println("═".repeat(60));
        System.out.println();
    }
    
    /**
     * Display main menu
     */
    private static void displayMenu() {
        System.out.println("\n" + "═".repeat(60));
        System.out.println("║" + centerText("MAIN MENU", 58) + "║");
        System.out.println("═".repeat(60));
        System.out.println("  1.  Add New Order");
        System.out.println("  2.  Display All Orders");
        System.out.println("─".repeat(60));
        System.out.println("  3.  Sort by Order ID (Bubble Sort)");
        System.out.println("  4.  Sort by Amount (Bubble Sort)");
        System.out.println("  5.  Sort by Customer Name (Bubble Sort)");
        System.out.println("  6.  Sort by Date (Bubble Sort)");
        System.out.println("─".repeat(60));
        System.out.println("  7.  Search Order by ID");
        System.out.println("  8.  Search Orders by Customer Name");
        System.out.println("  9.  Search Orders by Status");
        System.out.println("─".repeat(60));
        System.out.println("  10. Update Order");
        System.out.println("  11. Delete Order");
        System.out.println("─".repeat(60));
        System.out.println("  12. Add Sample Data");
        System.out.println("  13. About");
        System.out.println("  0.  Exit");
        System.out.println("═".repeat(60));
    }
    
    /**
     * Display about information
     */
    private static void displayAbout() {
        System.out.println("\n" + "═".repeat(60));
        System.out.println("║" + centerText("ABOUT THIS PROJECT", 58) + "║");
        System.out.println("═".repeat(60));
        System.out.println("\n  Project: Order Management System");
        System.out.println("  Algorithm: Bubble Sort");
        System.out.println("  Language: Java");
        System.out.println("\n  Description:");
        System.out.println("  This system demonstrates the implementation of Bubble Sort");
        System.out.println("  algorithm for efficiently sorting and searching customer");
        System.out.println("  order records.");
        System.out.println("\n  Features:");
        System.out.println("  • Add, Update, Delete Orders");
        System.out.println("  • Sort by ID, Amount, Name, Date using Bubble Sort");
        System.out.println("  • Search by ID, Customer Name, Status");
        System.out.println("  • Display formatted order records");
        System.out.println("\n  Time Complexity:");
        System.out.println("  • Best Case: O(n) - Already sorted");
        System.out.println("  • Average Case: O(n²)");
        System.out.println("  • Worst Case: O(n²)");
        System.out.println("\n  Space Complexity: O(1) - In-place sorting");
        System.out.println("\n" + "═".repeat(60));
    }
    
    /**
     * Display goodbye message
     */
    private static void displayGoodbye() {
        System.out.println("\n" + "═".repeat(60));
        System.out.println("║" + " ".repeat(58) + "║");
        System.out.println("║" + centerText("Thank you for using", 58) + "║");
        System.out.println("║" + centerText("Order Management System!", 58) + "║");
        System.out.println("║" + " ".repeat(58) + "║");
        System.out.println("═".repeat(60));
        System.out.println();
    }
    
    /**
     * Pause screen and wait for user input
     */
    private static void pauseScreen(Scanner scanner) {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    /**
     * Center text within a given width
     */
    private static String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < padding; i++) {
            result.append(" ");
        }
        result.append(text);
        while (result.length() < width) {
            result.append(" ");
        }
        return result.toString();
    }
}
