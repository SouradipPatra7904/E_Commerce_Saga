package souradippatra.payment.listener;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import souradippatra.common.events.InventoryReservedEvent;

@Component
public class InventoryReservedListener {

    @KafkaListener(topics = "inventory_reserved", groupId = "payment-group")
    public void handle(InventoryReservedEvent event) {
        System.out.println("Received InventoryReservedEvent → Processing payment for order: " + event.getOrderId());
        System.out.println("Payment completed successfully ✅");
    }
}
