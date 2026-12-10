package praktikum.module5;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapMain {
    public static void main(String[] args) {
        HashMap<String, String> ticketData = new HashMap<>();

        ticketData.put("TKT001", "Andi");
        ticketData.put("TKT002", "Budi");
        ticketData.put("TKT003", "Citra");

        System.out.println("=== Ticket List ===");
        for (Map.Entry<String, String> ticket : ticketData.entrySet()) {
            System.out.println("Ticket ID: " + ticket.getKey() + " | Passenger: " + ticket.getValue());
        }

        String ticketIdToFind = "TKT002";
        String passengerName = ticketData.get(ticketIdToFind);

        if (passengerName != null) {
            System.out.println("\nPassenger for " + ticketIdToFind + " : " + passengerName);
        } else {
            System.out.println("\nTicket: " + ticketIdToFind + " was not found");
        }

        String ticketIdToCheck = "TKT004";
        if (ticketData.containsKey(ticketIdToCheck)) {
            System.out.println("\nTicket " + ticketIdToCheck + " is available in the system");
        } else {
            System.out.println("\nTicket " + ticketIdToCheck + " is not available");
        }

        String ticketIdToRemove = "TKT001";
        ticketData.remove(ticketIdToRemove);

        System.out.println("\nTicket data after removing " + ticketIdToRemove + ":");
        System.out.println(ticketData);

        System.out.println(ticketData.containsKey(ticketIdToCheck));

//        System.out.println(ticketData.containsKey("TKT003"));
//        System.out.println(ticketData.containsValue("Budi"));
    }
}
