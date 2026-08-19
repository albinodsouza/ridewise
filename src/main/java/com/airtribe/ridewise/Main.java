package com.airtribe.ridewise;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.model.VehicleType;
import com.airtribe.ridewise.service.DriverService;
import com.airtribe.ridewise.service.RideService;
import com.airtribe.ridewise.service.RiderService;
import com.airtribe.ridewise.strategy.DefaultFareStrategy;
import com.airtribe.ridewise.strategy.NearestDriverStrategy;

import java.util.List;
import java.util.Scanner;

public class Main {

    private final Scanner scanner;

    private final RiderService riderService;
    private final DriverService driverService;
    private final RideService rideService;

    public Main() {

        scanner = new Scanner(System.in);

        riderService = new RiderService();
        driverService = new DriverService();

        rideService = new RideService(
                driverService,
                new NearestDriverStrategy(),
                new DefaultFareStrategy()
        );
    }

    public static void main(String[] args) {

        Main application = new Main();

        application.start();
    }

    public void start() {

        boolean running = true;

        System.out.println("=================================");
        System.out.println("       Welcome to RideWise       ");
        System.out.println("=================================");

        while (running) {

            displayMenu();

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    addRider();
                    break;

                case "2":
                    addDriver();
                    break;

                case "3":
                    viewAvailableDrivers();
                    break;

                case "4":
                    requestRide();
                    break;

                case "5":
                    completeRide();
                    break;

                case "6":
                    viewRides();
                    break;

                case "7":
                    running = false;
                    System.out.println(
                            "\nThank you for using RideWise!"
                    );
                    break;

                default:
                    System.out.println(
                            "\nInvalid option. Please choose 1-7."
                    );
            }
        }

        scanner.close();
    }

    private void displayMenu() {

        System.out.println();
        System.out.println("----------- Main Menu -----------");
        System.out.println("1. Add Rider");
        System.out.println("2. Add Driver");
        System.out.println("3. View Available Drivers");
        System.out.println("4. Request Ride");
        System.out.println("5. Complete Ride");
        System.out.println("6. View Rides");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }

    private void addRider() {

        System.out.println("\n------ Add Rider ------");

        String name = readNonEmptyString(
                "Enter rider name: "
        );

        String location = readNonEmptyString(
                "Enter rider location: "
        );

        Rider rider = riderService.registerRider(
                name,
                location
        );

        System.out.println(
                "\nRider registered successfully!"
        );

        System.out.println(rider);
    }

    private void addDriver() {

        System.out.println("\n------ Add Driver ------");

        String name = readNonEmptyString(
                "Enter driver name: "
        );

        String location = readNonEmptyString(
                "Enter driver location: "
        );

        VehicleType vehicleType =
                readVehicleType();

        Driver driver =
                driverService.registerDriver(
                        name,
                        location,
                        vehicleType
                );

        System.out.println(
                "\nDriver registered successfully!"
        );

        System.out.println(driver);
    }

    private void viewAvailableDrivers() {

        System.out.println(
                "\n------ Available Drivers ------"
        );

        List<Driver> drivers =
                driverService.getAvailableDrivers();

        if (drivers.isEmpty()) {

            System.out.println(
                    "No drivers are currently available."
            );

            return;
        }

        for (Driver driver : drivers) {
            System.out.println(driver);
        }
    }

    private void requestRide() {

        System.out.println("\n------ Request Ride ------");

        String riderId = readNonEmptyString(
                "Enter rider ID: "
        );

        Rider rider =
                riderService.getRiderById(riderId);

        if (rider == null) {

            System.out.println(
                    "Rider not found: " + riderId
            );

            return;
        }

        double distance =
                readPositiveDouble(
                        "Enter ride distance in km: "
                );

        try {

            Ride ride =
                    rideService.requestRide(
                            rider,
                            distance
                    );

            System.out.println(
                    "\nRide requested successfully!"
            );

            System.out.println(ride);

            if (ride.getFareReceipt() != null) {

                System.out.println(
                        "Fare: ₹"
                                + ride.getFareReceipt().getAmount()
                );
            }

        } catch (RuntimeException exception) {

            System.out.println(
                    "\nUnable to request ride: "
                            + exception.getMessage()
            );
        }
    }

    private void completeRide() {

        System.out.println(
                "\n------ Complete Ride ------"
        );

        String rideId = readNonEmptyString(
                "Enter ride ID: "
        );

        try {

            rideService.completeRide(rideId);

            System.out.println(
                    "\nRide completed successfully!"
            );

            Ride ride =
                    rideService.getRideById(rideId);

            System.out.println(ride);

        } catch (RuntimeException exception) {

            System.out.println(
                    "\nUnable to complete ride: "
                            + exception.getMessage()
            );
        }
    }

    private void viewRides() {

        System.out.println(
                "\n------ All Rides ------"
        );

        List<Ride> rides =
                rideService.getAllRides();

        if (rides.isEmpty()) {

            System.out.println(
                    "No rides have been created yet."
            );

            return;
        }

        for (Ride ride : rides) {

            System.out.println(ride);

            if (ride.getFareReceipt() != null) {

                System.out.println(
                        "  Fare: ₹"
                                + ride.getFareReceipt().getAmount()
                );

                System.out.println(
                        "  Generated At: "
                                + ride.getFareReceipt()
                                .getGeneratedAt()
                );
            }

            System.out.println();
        }
    }

    private VehicleType readVehicleType() {

        while (true) {

            System.out.println();
            System.out.println("Select vehicle type:");
            System.out.println("1. BIKE");
            System.out.println("2. AUTO");
            System.out.println("3. CAR");

            System.out.print("Enter choice: ");

            String choice =
                    scanner.nextLine();

            switch (choice) {

                case "1":
                    return VehicleType.BIKE;

                case "2":
                    return VehicleType.AUTO;

                case "3":
                    return VehicleType.CAR;

                default:
                    System.out.println(
                            "Invalid vehicle type. Please choose 1-3."
                    );
            }
        }
    }

    private String readNonEmptyString(
            String message
    ) {

        while (true) {

            System.out.print(message);

            String input =
                    scanner.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println(
                    "Input cannot be empty. Please try again."
            );
        }
    }

    private double readPositiveDouble(
            String message
    ) {

        while (true) {

            System.out.print(message);

            String input =
                    scanner.nextLine().trim();

            try {

                double value =
                        Double.parseDouble(input);

                if (value > 0) {
                    return value;
                }

                System.out.println(
                        "Value must be greater than 0."
                );

            } catch (NumberFormatException exception) {

                System.out.println(
                        "Please enter a valid number."
                );
            }
        }
    }
}