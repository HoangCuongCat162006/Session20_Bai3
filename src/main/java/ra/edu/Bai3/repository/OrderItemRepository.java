package ra.edu.Bai3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.Bai3.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
