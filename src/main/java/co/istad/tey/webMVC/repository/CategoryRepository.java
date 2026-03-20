package co.istad.tey.webMVC.repository;

import co.istad.tey.webMVC.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends
        JpaRepository<Category,Integer> {
}
