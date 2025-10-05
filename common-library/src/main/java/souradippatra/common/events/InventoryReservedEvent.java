// InventoryReservedEvent.java
package souradippatra.common.events;

import java.util.UUID;

public class InventoryReservedEvent {
    private UUID orderId;
    private String productId;
    private int quantity;

    public InventoryReservedEvent() {}

    public InventoryReservedEvent(UUID orderId, String productId, int quantity) {
        this.orderId = orderId;
        this.productId = productId;
        this.quantity = quantity;
    }

    public UUID getOrderId() { return orderId; }
    public String getProductId() { return productId; }
    public int getQuantity() { return quantity; }
}
