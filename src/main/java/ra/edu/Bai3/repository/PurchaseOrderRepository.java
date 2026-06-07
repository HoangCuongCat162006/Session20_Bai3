package ra.edu.Bai3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.Bai3.entity.AppUser;
import ra.edu.Bai3.entity.PurchaseOrder;

import java.util.List;

public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {
    List<PurchaseOrder> findAllByUser(AppUser user);
}
