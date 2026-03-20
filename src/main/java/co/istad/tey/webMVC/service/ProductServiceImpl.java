package co.istad.tey.webMVC.service;

import co.istad.tey.webMVC.domain.Category;
import co.istad.tey.webMVC.domain.Product;
import co.istad.tey.webMVC.dto.CreateProductRequest;
import co.istad.tey.webMVC.dto.ProductResponse;
import co.istad.tey.webMVC.mapper.ProductMapper;
import co.istad.tey.webMVC.repository.CategoryRepository;
import co.istad.tey.webMVC.repository.ProductRepository;
import co.istad.tey.webMVC.util.GenerateUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    private final ProductMapper productMapper;

    @Override
    public Page<ProductResponse> getProducts(int pageNumber, int pageSize) {

        Pageable pageable = PageRequest.of(pageNumber, pageSize);

        return productRepository
                .findAll(pageable)
                .map(productMapper::productToProductResponse);
    }

    @Override
    public ProductResponse createNew(CreateProductRequest createProductRequest) {
        // TODO: write your business logic
        // 1. Validate category ID (exists or not)
        Category category = categoryRepository
                .findById(createProductRequest.categoryId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category ID not found"
                ));

        // 2. Transfer data from DTO to Entity
        Product product = new Product();
        product.setName(createProductRequest.name());
        product.setPrice(createProductRequest.price());
        product.setQty(createProductRequest.qty());
        product.setDescription(createProductRequest.description());
        product.setCategory(category);

        // 3. System data
        product.setCode(GenerateUtil.randomProductCode());
        product.setIsAvailable(true);

        // 4. Save into database
        product = productRepository.save(product);

        // 5. Transfer data from Entity to DTO
        return productMapper.productToProductResponse(product);
    }
}
