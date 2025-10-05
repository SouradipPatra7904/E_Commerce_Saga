package souradippatra.order.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import souradippatra.common.events.OrderCreatedEvent;
import souradippatra.order.entity.Order;
import souradippatra.order.repository.OrderRepository;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public OrderService(OrderRepository orderRepository, KafkaTemplate<String, Object> kafkaTemplate) {
        this.orderRepository = orderRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    public Order createOrder(Order order) {
        order.setStatus("CREATED");
        Order saved = orderRepository.save(order);

        // publish event
        OrderCreatedEvent event = new OrderCreatedEvent(
                saved.getId(), saved.getProductId(), saved.getQuantity(), saved.getAmount()
        );
        kafkaTemplate.send("order_created", event);

        return saved;
    }
}
