import java.util.NoSuchElementException;
import java.util.Scanner;

public class Menu {

    private final Scanner in = new Scanner(System.in);
    public String ask(String prompt) {
        System.out.print(prompt);
        try {
            return in.nextLine();
        } catch (NoSuchElementException e) {
            throw new IllegalArgumentException("No more input");
        }
    }
    public void showMessage(String message) {
        System.out.println(message);
    }

    public void showError(String message) {
        System.out.println("! " + message);
    }

    public void showMainMenu(String name, int money, int miles) {
        System.out.println();
        System.out.println("=== LIFT OFF ===  " + name + "  |  $" + money + "  |  " + miles + " miles");
        System.out.println("  1. Choose a flight");
        System.out.println("  2. Buy a ticket");
        System.out.println("  3. Board flight");
        System.out.println("  4. Quit");
    }

    public void showFlights(String[] destination, int[] flightNumber, int[] distance) {
        if(!(destination.length == flightNumber.length && distance.length == flightNumber.length && destination.length == distance.length)) {
            throw new IllegalArgumentException("Arrays must have the same length");
        }
        System.out.println();
        System.out.println("Flights:");
        for (int i = 0; i < destination.length; i++) {
            System.out.println("  " + (i + 1) + ". Flight " + flightNumber[i] + " to " + destination[i] + " (" + distance[i] + " miles)");
        }
    }

    public void showSeatMap(boolean[][] vipSeats, boolean[][] seats, int[] prices) {
        System.out.println();
        int width = seats[0].length;
        if (vipSeats.length > 0 && vipSeats[0].length > width) {
            width = vipSeats[0].length;
        }
        StringBuilder header = new StringBuilder("          ");
        for (int c = 0; c < width; c++) {
            header.append(" ").append((char) ('A' + c)).append("  ");
        }
        System.out.println(header);
        int row = 1;
        for (int i = 0; i < vipSeats.length; i++) {
            System.out.println(seatRow("VIP", row, vipSeats[i]));
            row++;
        }
        for (int i = 0; i < seats.length; i++) {
            System.out.println(seatRow("   ", row, seats[i]));
            row++;
        }
        System.out.println("  [X] = taken, [ ] = free");
        System.out.println("  Prices - VIP seat $" + prices[0] + ", regular seat $" + prices[1]
                + ", random seat $" + prices[2]);
    }

    public void showTicket(String name, String destination, int seatNumber, char seatPos,
                           int group, int price) {
        System.out.println();
        System.out.println("+----------------------------------+");
        System.out.println("|           BOARDING PASS          |");
        System.out.println("+----------------------------------+");
        System.out.println("  Passenger - " + name);
        System.out.println("  To        - " + destination);
        System.out.println("  Seat      - " + seatNumber + seatPos);
        System.out.println("  Boarding  - " + groupName(group));
        System.out.println("  Paid      - $" + price);
        System.out.println("+----------------------------------+");
    }

    /** Status arrays hold the group, position in group, passengers ahead, estimated wait in seconds, and boarded as 1 or 0. */
    public void showBoardingOpened(int boardingGroup, int userPos, int aheadOfUser) {
        System.out.println();
        System.out.println("Boarding is open! You are in " + groupName(boardingGroup) + ", place "
                + userPos + " in your line.");
        System.out.println("  " + aheadOfUser + " people are ahead of you.");
    }

    /** Prints the wait only when few people are ahead or every fifth person, to keep the output short. */
    public void showBoardingProgress(int aheadOfUser) {
        if (aheadOfUser <= 5 || aheadOfUser % 5 == 0) {
            System.out.println("  Boarding... " + aheadOfUser + " ahead of you.");
        }
    }

    private String seatRow(String section, int row, boolean[] taken) {
        StringBuilder sb = new StringBuilder();
        sb.append(section).append(" ").append(String.format("%3d", row)).append("   ");
        for (int i = 0; i < taken.length; i++) {
            if (taken[i]) {
                sb.append("[X]");
            } else {
                sb.append("[ ]");
            }
            sb.append(" ");
        }
        return sb.toString();
    }

    private String groupName(int group) {
        if (group == 0) {
            return "Priority";
        }
        return "Group " + group;
    }
}