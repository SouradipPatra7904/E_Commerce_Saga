package souradippatra.payment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Payment Service.
 *
 * Responsibilities:
 * - Listens for InventoryReservedEvent
 * - Processes payment (mock implementation)
 * - Publishes PaymentCompletedEvent or PaymentFailedEvent
 */
@SpringBootApplication
public class PaymentServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(PaymentServiceApplication.class, args);
        System.out.println("✅ Payment Service started successfully on port 9393");
    }
}
