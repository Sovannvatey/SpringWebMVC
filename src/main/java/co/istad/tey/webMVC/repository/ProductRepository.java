package co.istad.tey.webMVC.repository;

import co.istad.tey.webMVC.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends
        JpaRepository<Product, String> {
}
