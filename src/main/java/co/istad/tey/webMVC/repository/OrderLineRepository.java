package co.istad.tey.webMVC.repository;

import co.istad.tey.webMVC.domain.OrderLine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OrderLineRepository extends
        JpaRepository<OrderLine, UUID> {

}
