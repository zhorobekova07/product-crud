package tentech.productcrud.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tentech.productcrud.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
