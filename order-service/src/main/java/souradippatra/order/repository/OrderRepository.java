package souradippatra.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import souradippatra.order.entity.Order;
import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> { }
