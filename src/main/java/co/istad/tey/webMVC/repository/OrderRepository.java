package co.istad.tey.webMVC.repository;

import co.istad.tey.webMVC.domain.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OrderRepository extends
        JpaRepository<Order, UUID> {

}
