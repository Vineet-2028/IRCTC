package org.example;

import org.example.entities.Train;
import org.example.entities.User;
import org.example.services.UserBookingService;
import org.example.util.UserServiceUtil;

import java.io.IOException;
import java.util.*;

public class App {

    public static void main(String[] args) {
        System.out.println("===== Running Train Booking System =====");
        Scanner sc = new Scanner(System.in);
        int option = 0;
        Train trainSelectedForBooking = null;
        UserBookingService userBookingService;
        try {
            userBookingService = new UserBookingService();
        } catch (IOException ex) {
            System.out.println("Failed to start application");
            ex.printStackTrace();
            return;
        }
        while (option != 7) {
            System.out.println("\nChoose option:");
            System.out.println("1. Sign up");
            System.out.println("2. Login");
            System.out.println("3. Fetch Bookings");
            System.out.println("4. Search Trains");
            System.out.println("5. Book a seat");
            System.out.println("6. Cancel my Bookings");
            System.out.println("7. Exit the App");
            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number");
                sc.next();
                continue;
            }
            option = sc.nextInt();
            switch (option) {
                case 1:
                    System.out.println("Enter the username to signup");
                    String nameToSignUp = sc.next();
                    System.out.println("Enter the password to signup");
                    String passwordToSignUp = sc.next();
                    User userToSignup = new User(
                            nameToSignUp,
                            passwordToSignUp,
                            UserServiceUtil.hashPassword(passwordToSignUp),
                            new ArrayList<>(),
                            UUID.randomUUID().toString()
                    );
                    userBookingService.signUp(userToSignup);
                    System.out.println("Signup successful");
                    break;
                case 2:
                    System.out.println("Enter the username to login");
                    String nameToLogin = sc.next();
                    System.out.println("Enter the password to login");
                    String passwordToLogin = sc.next();
                    User loginUser = new User(nameToLogin, passwordToLogin, null, new ArrayList<>(), null);
                    try {
                        userBookingService = new UserBookingService(loginUser);

                        if (userBookingService.loginUser()) {
                            System.out.println("Login successful");
                        } else {
                            System.out.println("Invalid username or password");
                        }
                    } catch (IOException e) {
                        System.out.println("Login failed due to system error");
                        e.printStackTrace();
                    }
                    break;

                case 3:
                    if (trainSelectedForBooking == null) {
                        System.out.println("Please search and select a train first");
                        break;
                    }
                    userBookingService.fetchBooking(trainSelectedForBooking);
                    break;
                case 4:
                    System.out.println("Type your source station");
                    String source = sc.next();
                    System.out.println("Type your destination station");
                    String destination = sc.next();
                    List<Train> trains = userBookingService.getTrains(source, destination);
                    if (trains.isEmpty()) {
                        System.out.println("No trains found");
                        break;
                    }
                    int index = 1;
                    for (Train t : trains) {
                        System.out.println(index++ + ". Train ID : " + t.getTrainId());
                        for (Map.Entry<String, String> entry : t.getStationTimes().entrySet()) {
                            System.out.println(
                                    "   Station " + entry.getKey() + " time: " + entry.getValue()
                            );
                        }
                    }
                    System.out.println("Select a train by typing 1,2,3...");
                    int choice = sc.nextInt();

                    if (choice < 1 || choice > trains.size()) {
                        System.out.println("Invalid train selection");
                        break;
                    }
                    trainSelectedForBooking = trains.get(choice - 1);
                    System.out.println("Train selected successfully");
                    break;
                case 5:
                    if (trainSelectedForBooking == null) {
                        System.out.println("Please select a train first");
                        break;
                    }
                    System.out.println("Select a seat out of these seats");
                    List<List<Integer>> seats =
                            userBookingService.fetchBooking(trainSelectedForBooking);
                    for (List<Integer> row : seats) {
                        for (Integer val : row) {
                            System.out.print(val + " ");
                        }
                        System.out.println();
                    }
                    System.out.println("Seat booking logic coming next");
                    break;
                case 6:
                    System.out.println("Cancel booking feature not implemented yet");
                    break;
                case 7:
                    System.out.println("Thank you for using Train Booking System");
                    break;
                default:
                    System.out.println("Invalid option");
            }
        }
    }
}
