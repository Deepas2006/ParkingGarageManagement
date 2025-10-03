package JavaAssignment2;
import java.util.*;
import java.time.*;

public class Payment {
	private static int counter = 1;
    private String paymentId;
    private double amount;
    private LocalDateTime paymentTime;

    public Payment(double amount) {
        this.paymentId = "P" + counter++;
        this.amount = amount;
        this.paymentTime = LocalDateTime.now();
    }

    public boolean processPayment() {
        System.out.println("Payment of ₹" + amount + " successful at " + paymentTime);
        return true;
    }
}

