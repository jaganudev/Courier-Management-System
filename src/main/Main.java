package main;

import java.util.*;
import model.*;
import dao.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CustomerDAO customerDAO = new CustomerDAO();
        CourierDAO courierDAO = new CourierDAO();

        while (true) {
            System.out.println("\n=== Courier Management System ===");
            System.out.println("1. Add Customer");
            System.out.println("2. View All Customers");
            System.out.println("3. Add Courier");
            System.out.println("4. View All Couriers");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter address: ");
                    String address = sc.nextLine();

                    Customer newCustomer = new Customer(0, name, phone, address);
                    customerDAO.addCustomer(newCustomer);
                    break;

                case 2:
                    System.out.println("\n--- Customer List ---");
                    for (Customer c : customerDAO.getAllCustomers()) {
                        System.out.println(c);
                    }
                    break;

                case 3:
                    System.out.print("Enter sender ID: ");
                    int senderId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter receiver name: ");
                    String receiver = sc.nextLine();
                    System.out.print("Enter destination: ");
                    String destination = sc.nextLine();
                    System.out.print("Enter weight (kg): ");
                    double weight = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter status: ");
                    String status = sc.nextLine();
                    System.out.print("Enter booking date (YYYY-MM-DD): ");
                    String date = sc.nextLine();

                    Courier newCourier = new Courier(0, senderId, receiver, destination, weight, status, date);
                    courierDAO.addCourier(newCourier);
                    break;

                case 4:
                    System.out.println("\n--- Courier List ---");
                    for (Courier c : courierDAO.getAllCouriers()) {
                        System.out.println(c);
                    }
                    break;

                case 5:
                    System.out.println("👋 Exiting the system... Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("⚠️ Invalid choice! Try again.");
            }
        }
    }
}
