package souradippatra.inventory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Inventory Service.
 *
 * Responsibilities:
 * - Listens for OrderCreatedEvent from Kafka
 * - Reserves stock in database
 * - Publishes InventoryReservedEvent or InventoryFailedEvent
 */
@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
        System.out.println("✅ Inventory Service started successfully on port 9292");
    }
}
