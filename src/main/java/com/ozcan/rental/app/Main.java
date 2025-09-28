package com.ozcan.rental.app;

import com.ozcan.rental.dao.*;
import com.ozcan.rental.model.*;
import com.ozcan.rental.service.*;
import com.ozcan.rental.util.HashUtil;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // DAO’lar
        UserDAO userDAO = new UserDAO();
        CarDAO carDAO = new CarDAO();
        RentalDAO rentalDAO = new RentalDAO();
        DepositDAO depositDAO = new DepositDAO();

        // Service’ler
        AuthService authService = new AuthService(userDAO);
        DepositService depositService = new DepositService(depositDAO);
        Object dep1ositService = null;
        RentalService rentalService = new RentalService(rentalDAO, dep1ositService);

        Scanner sc = new Scanner(System.in);
        User currentUser = null;

        while(true) {
            if(currentUser == null) {
                System.out.println("\n1. Login");
                System.out.println("2. Register");
                System.out.println("0. Exit");
                int choice = sc.nextInt(); sc.nextLine();

                if(choice == 1) {
                    System.out.print("Email: "); String email = sc.nextLine();
                    System.out.print("Password: "); String password = sc.nextLine();
                    currentUser = authService.login(email, password);
                    if(currentUser != null)
                        System.out.println("Login successful! Welcome " + currentUser.getName());
                    else
                        System.out.println("Invalid credentials!");

                } else if(choice == 2) {
                    System.out.print("Name: "); String name = sc.nextLine();
                    System.out.print("Email: "); String email = sc.nextLine();
                    System.out.print("Password: "); String password = sc.nextLine();
                    System.out.print("Role (ADMIN/CUSTOMER/CORPORATE): "); String role = sc.nextLine();
                    boolean isCorporate = role.equalsIgnoreCase("CORPORATE");
                    authService.register(name, email, password, role, isCorporate);

                } else if(choice == 0) break;

            } else {
                System.out.println("\n--- MENU ---");
                System.out.println("1. List Users (ADMIN only)");
                System.out.println("2. List Cars");
                System.out.println("3. Rent a Car");
                System.out.println("4. Logout");
                int choice = sc.nextInt(); sc.nextLine();

                switch(choice) {
                    case 1:
                        if(currentUser.getRole().equalsIgnoreCase("ADMIN")) {
                            List<User> users = userDAO.getAllUsers();
                            System.out.println("Tüm Kullanıcılar:");
                            for(User u : users) System.out.println(u);
                        } else {
                            System.out.println("Unauthorized!");
                        }
                        break;

                    case 2:
                        List<Car> cars = carDAO.getAllCars();
                        System.out.println("Tüm Araçlar:");
                        for(Car c : cars) System.out.println(c);
                        break;

                    case 3:
                        List<Car> availableCars = carDAO.getAllCars();
                        System.out.println("Kiralanabilir Araçlar:");
                        for(Car c : availableCars) System.out.println(c);

                        System.out.print("Car ID: "); int carId = sc.nextInt(); sc.nextLine();
                        Car selectedCar = null;
                        for(Car c : availableCars) if(c.getId() == carId) selectedCar = c;

                        if(selectedCar != null) {
                            System.out.print("Rental days: "); int days = sc.nextInt(); sc.nextLine();
                            LocalDate rentalDate = LocalDate.now();
                            LocalDate returnDate = rentalDate.plusDays(days);

                            rentalService.addRental(currentUser, selectedCar, rentalDate, returnDate);

                        } else {
                            System.out.println("Invalid Car ID!");
                        }
                        break;

                    case 4:
                        currentUser = null;
                        System.out.println("Logged out.");
                        break;
                }
            }
        }

        sc.close();
        System.out.println("Application exited.");
    }
}
