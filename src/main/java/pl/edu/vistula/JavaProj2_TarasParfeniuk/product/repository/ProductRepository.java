package pl.edu.vistula.JavaProj2_TarasParfeniuk.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.edu.vistula.JavaProj2_TarasParfeniuk.product.domain.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
