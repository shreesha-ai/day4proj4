package com.day4proj2;

import java.util.Scanner;

import com.day4proj2.exceptions.InvalidAgeException;
import com.day4proj2.exceptions.InvalidTitleException;
import com.day4proj2.models.Ticket;
import com.day4proj2.models.User;
import com.day4proj2.services.TicketService;
import com.day4proj2.util.LoggerUtil;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TicketService service = new TicketService();

        int choice;

        do {

            System.out.println("\n===== Ticket System =====");
            System.out.println("1. Add Ticket");
            System.out.println("2. List Tickets");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    try {

                        System.out.print("Enter User Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        if (age < 18) {
                            throw new InvalidAgeException("Age must be 18 or above.");
                        }

                        System.out.print("Enter Ticket ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Ticket Title: ");
                        String title = sc.nextLine();

                        if (title.trim().isEmpty()) {
                            throw new InvalidTitleException("Ticket title cannot be empty.");
                        }

                        User user = new User(name, age);

                        Ticket ticket = new Ticket(id, title, user);

                        service.addTicket(ticket);

                    } catch (InvalidAgeException | InvalidTitleException e) {

                        System.out.println("Error: " + e.getMessage());

                        LoggerUtil.logError(e.getMessage());
                    }

                    break;

                case 2:

                    service.displayTickets();

                    break;

                case 3:

                    System.out.println("Exiting Application...");
                    break;

                default:

                    System.out.println("Invalid choice.");
            }

        } while (choice != 3);

        sc.close();
    }
}