package JavaAssignment2;
import java.util.*;
import java.time.*;

public class ExitGate {
	public boolean allowExit(Ticket ticket, Payment payment) {
        System.out.println("Exit allowed for Ticket: " + ticket.getTicketId());
        ticket.getSpot().freeSpot();
        return true;
    }

}
