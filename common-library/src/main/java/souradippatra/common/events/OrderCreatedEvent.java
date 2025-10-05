// OrderCreatedEvent.java
package souradippatra.common.events;

import java.util.UUID;

public class OrderCreatedEvent {
    private UUID orderId;
    private String productId;
    private int quantity;
    private double amount;

    public OrderCreatedEvent() {}

    public OrderCreatedEvent(UUID orderId, String productId, int quantity, double amount) {
        this.orderId = orderId;
        this.productId = productId;
        this.quantity = quantity;
        this.amount = amount;
    }

    public UUID getOrderId() { return orderId; }
    public String getProductId() { return productId; }
    public int getQuantity() { return quantity; }
    public double getAmount() { return amount; }
}
