package main;

import java.util.Scanner;
import dao.PassengerDAO;
import dao.TicketDAO;
import dao.TrainDAO;
import model.Train;

public class MainApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TrainDAO trainDAO = new TrainDAO();
        PassengerDAO pdao = new PassengerDAO();
        TicketDAO tdao = new TicketDAO();

        while (true) {
            System.out.println("\n--- Railway Reservation System ---");
            System.out.println("1. Add Train");
            System.out.println("2. View Trains");
            System.out.println("3. Book Ticket");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine(); // clear buffer
                    System.out.print("Train Name: ");
                    String name = sc.nextLine();

                    System.out.print("Source: ");
                    String source = sc.nextLine();

                    System.out.print("Destination: ");
                    String dest = sc.nextLine();

                    System.out.print("Seats: ");
                    int seats = sc.nextInt();

                    Train t = new Train(name, source, dest, seats);
                    trainDAO.addTrain(t);
                    break;

                case 2:
                    trainDAO.viewTrains();
                    break;

                case 3:
                    sc.nextLine(); // clear buffer
                    System.out.print("Passenger Name: ");
                    String pname = sc.nextLine();

                    System.out.print("Age: ");
                    int age = sc.nextInt();

                    sc.nextLine();
                    System.out.print("Gender: ");
                    String gender = sc.nextLine();

                    System.out.print("Enter Train ID: ");
                    int trainId = sc.nextInt();

                    int pid = pdao.addPassenger(pname, age, gender);
                    tdao.bookTicket(pid, trainId);
                    break;

                case 4:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}