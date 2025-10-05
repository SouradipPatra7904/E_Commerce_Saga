package souradippatra.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Order Service.
 *
 * Responsibilities:
 * - Accepts and creates new orders via REST endpoints
 * - Publishes OrderCreatedEvent to Kafka
 * - Listens to inventory/payment status events
 * - Updates order status accordingly
 */
@SpringBootApplication
public class OrderServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
        System.out.println("✅ Order Service started successfully on port 9191");
    }
}
