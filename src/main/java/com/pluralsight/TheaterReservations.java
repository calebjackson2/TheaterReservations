package com.pluralsight;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class TheaterReservations {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Please enter your name: ");
        String fullName = in.nextLine().trim();
       int space = fullName.indexOf(" ");
       String firstName = fullName.substring(0, space);
       String lastName = fullName.substring(space + 1);
        System.out.println("What date will you be coming (mm/dd/yyyy): ");
        String dateInput = in.nextLine().trim();
        LocalDate date =LocalDate.parse(dateInput, DateTimeFormatter.ofPattern("M/d/yyyy"));
        System.out.println(" How many tickets would you like? ");
        int tickets = in.nextInt();
        String ticketWord = (tickets == 1) ? "ticket" : "tickets";
        System.out.printf("%d %s reserved for %s under %s, %s%n",tickets, ticketWord, date, lastName, firstName );

    }
}
