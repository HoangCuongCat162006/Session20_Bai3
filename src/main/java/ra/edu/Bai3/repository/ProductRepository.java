package ra.edu.Bai3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.Bai3.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
