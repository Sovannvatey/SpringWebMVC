package co.istad.tey.webMVC.service;

import co.istad.tey.webMVC.dto.CreateProductRequest;
import co.istad.tey.webMVC.dto.ProductResponse;
import org.springframework.data.domain.Page;

public interface ProductService {
    ProductResponse createNew(CreateProductRequest createProductRequest);
    Page<ProductResponse> getProducts(int pageNumber, int pageSize);
}
