package LabMST;
import java.util.*;

class EmployeeNotFoundException extends Exception {
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}

class ProductNotFoundException extends Exception {
    public ProductNotFoundException(String message) {
        super(message);
    }
}

public class LabMST {

    static HashMap<Integer, String> employeeMap = new HashMap<>();
    static HashMap<String, Double> productMap = new HashMap<>();

    public static void addEmployee(int id, String name) {
        employeeMap.put(id, name);
    }

    public static String getEmployeeName(int id) throws EmployeeNotFoundException {
        if (!employeeMap.containsKey(id)) {
            throw new EmployeeNotFoundException("Employee ID not found!");
        }
        return employeeMap.get(id);
    }

    public static void displayAllEmployees() {
        System.out.println("Employee Map: " + employeeMap);
    }

    public static void addProduct(String id, double price) {
        productMap.put(id, price);
    }

    public static void applyDiscount(String productId, double discount)
            throws ProductNotFoundException, IllegalArgumentException {

        if (!productMap.containsKey(productId)) {
            throw new ProductNotFoundException("Product ID not found!");
        }
        if (discount < 0 || discount > 100) {
            throw new IllegalArgumentException("Discount percentage must be between 0 and 100!");
        }

        double originalPrice = productMap.get(productId);
        double newPrice = originalPrice - (originalPrice * (discount / 100));
        productMap.put(productId, newPrice);
        System.out.println("New price for " + productId + ": $" + newPrice);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Select Question:");
        System.out.println("1. Employee Management (Q2)");
        System.out.println("2. Product Discounts (Q4)");
        System.out.print("Enter your choice: ");
        int questionChoice = sc.nextInt();
        sc.nextLine();

        if (questionChoice == 1) {
            int option;
            do {
                System.out.println("\n--- Employee Menu ---");
                System.out.println("1. Add Employee");
                System.out.println("2. Retrieve Employee by ID");
                System.out.println("3. Display All Employees");
                System.out.println("4. Exit");
                System.out.print("Choose an option: ");
                option = sc.nextInt();
                sc.nextLine();

                switch (option) {
                    case 1:
                        System.out.print("Enter Employee ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Employee Name: ");
                        String name = sc.nextLine();
                        addEmployee(id, name);
                        break;

                    case 2:
                        System.out.print("Enter Employee ID to retrieve: ");
                        int empId = sc.nextInt();
                        try {
                            String empName = getEmployeeName(empId);
                            System.out.println("Name for ID " + empId + ": " + empName);
                        } catch (EmployeeNotFoundException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;

                    case 3:
                        displayAllEmployees();
                        break;

                    case 4:
                        System.out.println("Exiting Employee Menu...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            } while (option != 4);

        } else if (questionChoice == 2) {
            int option;
            do {
                System.out.println("\n--- Product Menu ---");
                System.out.println("1. Add Product");
                System.out.println("2. Apply Discount");
                System.out.println("3. Display All Products");
                System.out.println("4. Exit");
                System.out.print("Choose an option: ");
                option = sc.nextInt();
                sc.nextLine();

                switch (option) {
                    case 1:
                        System.out.print("Enter Product ID: ");
                        String pid = sc.nextLine();
                        System.out.print("Enter Product Price: ");
                        double price = sc.nextDouble();
                        sc.nextLine();
                        addProduct(pid, price);
                        break;

                    case 2:
                        System.out.print("Enter Product ID to apply discount: ");
                        String productId = sc.nextLine();
                        System.out.print("Enter Discount Percentage: ");
                        double discount = sc.nextDouble();
                        try {
                            applyDiscount(productId, discount);
                        } catch (ProductNotFoundException | IllegalArgumentException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;

                    case 3:
                        System.out.println("Products: " + productMap);
                        break;

                    case 4:
                        System.out.println("Exiting Product Menu...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            } while (option != 4);

        } else {
            System.out.println("Invalid Question Choice!");
        }

        sc.close();
    }
}
