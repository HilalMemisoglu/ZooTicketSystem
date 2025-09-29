import java.util.Scanner;
import java.util.ArrayList;
public class TicketSystemProject {

  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    ArrayList<String> visitorNames = new ArrayList<>();

    System.out.println("Welcome to Edinburgh Zoo Ticket Booking!");
    System.out.print("Enter visit date: ");
    String visitDate = scan.nextLine();

    System.out.println("It can be visited between 10.00 and 14.00.");
    System.out.print("Enter the visit hour: ");
    float visitHour = scan.nextFloat();
    scan.nextLine();

    if (visitHour < 10 || visitHour > 14) {
      System.out.println("Invalid hour selected. Booking process terminated.");
      scan.close();
      return;
    }

    System.out.println("Available ticket types: child, adult, senior");
    System.out.print("Enter ticket details(example: 2 adult, 1 child): ");
    String ticketDetails = scan.nextLine().toLowerCase();
    String[] tickets = ticketDetails.split(",");

    int totalCost = 0;

    for (String ticket : tickets) {
      ticket = ticket.trim();
      String[] parts = ticket.split(" ");

      if (parts.length == 2) {
        int quantity = Integer.parseInt(parts[0]);
        String type = parts[1];
        int price = 0;

        if (type.equals("child"))
          price = 10;
        else if (type.equals("adult"))
          price = 20;
        else if (type.equals("senior"))
          price = 15;
        else {
          System.out.println("Invalid ticket type: " + type);
          scan.close();
          return;
        }
        for (int i = 0; i < quantity; i++) {
            System.out.print("Enter name and surname for " + type + " ticket " + (i+1) + ": ");
            String name = scan.nextLine();
            visitorNames.add(name);
        }
        totalCost += price * quantity;
      } 
      else {
        System.out.println("Invalid input format: " + ticket);
        scan.close();
        return;
      }
    }
    System.out.println("---------------");
    System.out.println("Visit Date: " + visitDate);
    System.out.println("Visit Hour: " + visitHour);
    System.out.println("Visitor Names:");
    for (String visitor : visitorNames)
        System.out.println(visitor);
    System.out.println("Total Cost: " + totalCost + " USD");
    System.out.println("---------------");

    System.out.print("Confirm booking? (yes or no): ");
    String confirm = scan.nextLine();

    if (confirm.equalsIgnoreCase("yes"))
      System.out.println("\nBooking confirmed! Enjoy your visit to Edinburgh Zoo.");
    else
      System.out.println("Booking cancelled.");
    scan.close();
  }
}