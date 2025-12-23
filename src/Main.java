
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        VendorDAO dao = new VendorDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Vendor Management System ---");
            System.out.println("1. Add Vendor");
            System.out.println("2. View Vendors");
            System.out.println("3. Search Vendor");
            System.out.println("4. Delete Vendor");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Vendor ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Vendor Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    Vendor newVendor = new Vendor(id, name, email, phone);
                    dao.addVendor(newVendor);
                    break;

                case 2:
                    System.out.println("\nList of Vendors:");
                    for (Vendor v : dao.getAllVendors()) {
                        System.out.println(v);
                    }
                    break;

                case 3:
                    System.out.print("Enter Vendor ID to search: ");
                    int searchId = sc.nextInt();
                    Vendor vendor = dao.searchVendor(searchId);
                    if (vendor != null) {
                        System.out.println("Vendor found: " + vendor);
                    } else {
                        System.out.println("Vendor not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Vendor ID to delete: ");
                    int deleteId = sc.nextInt();
                    dao.deleteVendor(deleteId);
                    break;

                case 5:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
