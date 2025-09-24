

import java.util.Scanner;

public class Cinema {

    public static void main(String[] args) {
        int totalIncome = 0;
        int currentIncome = 0;
        int purchasedTickets = 0;
        double percentage = 0;

        // Write your code here
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number of rows:");
        int numberOfRows = scanner.nextInt();
        System.out.println("Enter the number of seats in each row:");
        int numberOfSeats = scanner.nextInt();

        totalIncome = totalIncome(numberOfRows, numberOfSeats);
        String[][] seatArrangement = new String[numberOfRows][numberOfSeats];

        // Initializing the seating arrangements
        for (int i = 0; i < numberOfRows; i++) {
            for (int j = 0; j < numberOfSeats; j++) {
                seatArrangement[i][j] = "S";
            }
        }

        int userChoice;
        do {
            System.out.println("\n1. Show the seats");
            System.out.println("2. Buy a ticket");
            System.out.println("3. Statistics");
            System.out.println("0. Exit");
            userChoice = scanner.nextInt();

            switch (userChoice) {

                case 1:
                    printSeats(seatArrangement);
                    break;
                case 2:
                    // Seat booking
                    int[] seat = getValidSeat(seatArrangement, scanner);
                    int rowNumber = seat[0];
                    int seatNumber = seat[1];

                    seatArrangement[rowNumber - 1][seatNumber - 1] = "B";

                // Ticket price calculation
                    int totalSeats = numberOfRows * numberOfSeats;
                    int frontHalf = (numberOfRows / 2);
                    int ticketPrice;

                    if (totalSeats > 60) {
                        if (rowNumber <= frontHalf) {
                            ticketPrice = 10;
                            System.out.println("Ticket price: $" + ticketPrice);
                            currentIncome += ticketPrice;
                            purchasedTickets++;
                        } else {
                            ticketPrice = 8;
                            System.out.println("Ticket price: $" + ticketPrice);
                            currentIncome += ticketPrice;
                            purchasedTickets++;
                        }
                    } else {
                        ticketPrice = 10;
                        System.out.println("Ticket price: $" + ticketPrice);
                        currentIncome += ticketPrice;
                        purchasedTickets++;
                    }
                    break;
                case 3:
                    percentage = (double)purchasedTickets /(numberOfRows * numberOfSeats) * 100;
                    System.out.printf("\nNumber of purchased tickets: %d %n" +
                            "Percentage: %.2f%%  %n" +
                            "Current Income: $%d %n" +
                            "Total Income: $%d %n", purchasedTickets,percentage, currentIncome, totalIncome);
                    break;
                case 0:
                    break;
            }
        } while (userChoice != 0);

    }

    public static void printSeats(String[][] cinemaRoom) {
        int rows = cinemaRoom.length;
        int seats = cinemaRoom[0].length;

        System.out.print("\nCinema:\n ");
        for (int i = 1; i <= cinemaRoom[0].length; i++) System.out.print(" " + i);

        for (int i = 0; i < rows; i++) {
            System.out.println();
            System.out.print(i+1);

            for (int j = 0; j < seats; j++) {
                System.out.print(" " + cinemaRoom[i][j]);
            }
        }
        System.out.println();
    }


    public static int[] getValidSeat(String[][] seatArrangement, Scanner scanner) {
        int rowNumber, seatNumber;

        while (true) {
            System.out.println("Enter a row number:");
            rowNumber = scanner.nextInt();
            System.out.println("Enter a seat number in that row:");
            seatNumber = scanner.nextInt();

            boolean outOfBounds = rowNumber < 1 || rowNumber > seatArrangement.length ||
                    seatNumber < 1 || seatNumber > seatArrangement[rowNumber - 1].length;

            if (outOfBounds) {
                System.out.println("\nWrong Input!");
                continue;
            }

            if (seatArrangement[rowNumber - 1][seatNumber - 1].equals("B")) {
                System.out.println("\nThat ticket has already been purchased!");
                continue;
            }

            return new int[]{rowNumber, seatNumber};
        }
    }

    public static int totalIncome(int rows, int seats) {
        int ticketPrice = 10;
        int totalPrice;
        int totalSeats = rows * seats;
        if (totalSeats > 60){
            int frontHalf = (10 * seats) * (rows /2);
            int backHalf = ((8 * seats) * ((rows /2) + (rows % 2)));
            totalPrice = frontHalf + backHalf;
        }else
            totalPrice = (seats * ticketPrice) * rows;

        return totalPrice;
    }
}


