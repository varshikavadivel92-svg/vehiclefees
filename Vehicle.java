vehicle.java

package parking.modelpkg;

public class Vehicle {
    private int ticketId;
    private String vehicleNumber;
    private String vehicleType;
    private long entryTime;
    private long exitTime;
    private double fee;

    public Vehicle(int ticketId, String vehicleNumber, String vehicleType) {
        this.ticketId = ticketId;
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.entryTime = System.currentTimeMillis();
    }

    public int getTicketId() {
        return ticketId;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public long getEntryTime() {
        return entryTime;
    }

    public void setExitTime(long exitTime) {
        this.exitTime = exitTime;
    }

    public long getExitTime() {
        return exitTime;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    public double getFee() {
        return fee;
    }
}

                            
ParkingService.java

package parking.servicepkg;
import parking.modelpkg.*;

public class ParkingService {

    int id = 1;

    int[] ticketIds = new int[10];
    String[] types = new String[10];
    double[] fees = new double[10];
    int count = 0;

  
    public void parkVehicle(String num, String type) {

        ticketIds[count] = id;
        types[count] = type;

        System.out.println("Vehicle Parked");
        System.out.println("Ticket ID: " + id);

        id++;
        count++;
    }

  
    public void exitVehicle(int ticketId) {

        for (int i = 0; i < count; i++) {

            if (ticketIds[i] == ticketId) {

                double fee;

                if (types[i].equalsIgnoreCase("bike")) {
                    fee = 10;
                } else if (types[i].equalsIgnoreCase("car")) {
                    fee = 20;
                } else {
                    fee = 30;
                }

                fees[i] = fee;

                System.out.println("Vehicle Exited");
                System.out.println("Fee: ₹" + fee);
                return;
            }
        }

        System.out.println("Invalid Ticket ID");
    }

    public void generateReport() {

        double total = 0;

        System.out.println("\n--- Parking Report ---");

        for (int i = 0; i < count; i++) {

            System.out.println("Ticket ID: " + ticketIds[i]);
            System.out.println("Type: " + types[i]);

            if (fees[i] == 0) {
                System.out.println("Fee: Not Paid");
            } else {
                System.out.println("Fee: ₹" + fees[i]);
                total += fees[i];
            }

            System.out.println("----------------------");
        }

        System.out.println("Total Revenue: ₹" + total);
    }
}

Main.java

package parking.mainpkg;

import parking.servicepkg.ParkingService;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ParkingService service = new ParkingService();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1. Park Vehicle");
            System.out.println("2. Exit Vehicle");
            System.out.println("3. Generate Report");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Vehicle Number: ");
                    String num = sc.next();

                    System.out.print("Enter Type (Bike/Car/Truck): ");
                    String type1 = sc.next(); 

                    service.parkVehicle(num, type1);
                    break;

                case 2:
                    System.out.print("Enter Ticket ID: ");
                    int id = sc.nextInt();

                    service.exitVehicle(id);
                    break;

                case 3:
                    service.generateReport();
                    break;

                case 4:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}



