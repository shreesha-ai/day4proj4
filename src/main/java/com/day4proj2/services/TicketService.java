package com.day4proj2.services;

import java.util.ArrayList;

import com.day4proj2.models.Ticket;

public class TicketService {

    private ArrayList<Ticket> tickets = new ArrayList<>();

    public void addTicket(Ticket ticket) {
        tickets.add(ticket);
        System.out.println("Ticket added successfully!");
    }

    public void displayTickets() {

        if (tickets.isEmpty()) {
            System.out.println("No tickets found.");
            return;
        }

        for (Ticket ticket : tickets) {
            System.out.println(ticket);
        }
    }
}