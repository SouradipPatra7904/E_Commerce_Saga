package souradippatra.inventory.listener;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import souradippatra.common.events.InventoryReservedEvent;
import souradippatra.common.events.OrderCreatedEvent;

@Component
public class OrderCreatedListener {
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public OrderCreatedListener(KafkaTemplate<String, Object> kafkaTemplate){
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "order_created", groupId = "inventory-group")
    public void handle(OrderCreatedEvent event){
        System.out.println("Received OrderCreatedEvent: " + event.getOrderId());

        //Simulation of stock reservation
        InventoryReservedEvent inventoryReservedEvent = new InventoryReservedEvent(
            event.getOrderId(), event.getProductId(), event.getQuantity());

            kafkaTemplate.send("inventory_reserved", inventoryReservedEvent);
            System.out.println("Published InventoryReservedEvent for order: " + event.getOrderId());
    }
}
