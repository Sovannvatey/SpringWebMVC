package co.istad.tey.webMVC.web.controller;

import co.istad.tey.webMVC.dto.CreateProductRequest;
import co.istad.tey.webMVC.dto.ProductResponse;
import co.istad.tey.webMVC.dto.UpdateProoductRequest;
import co.istad.tey.webMVC.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Slf4j

@RestController
@RequestMapping("/api/v1/flavours")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/{code}")
    public ProductResponse getFlavourByCode(
            @PathVariable Integer code
    ){
        log.info("getProductById: {}", code);
        return null;
    }

    @GetMapping()
    public Page<ProductResponse> getFlavours(
            @RequestParam(required = false, defaultValue = "0") int pageNumber,
            @RequestParam(required = false, defaultValue = "25") int pageSize
            ){
        return productService.getProducts(pageNumber, pageSize);
    }



    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ProductResponse createNew(
            @Valid @RequestBody CreateProductRequest createFlavorRequest
    ){
        log.info("CreateProductRequest: {}", createFlavorRequest);
        return productService.createNew(createFlavorRequest);
    }

    @PatchMapping("/{code}")
    public ProductResponse patchByCode(
            @PathVariable Integer code,
            @RequestBody UpdateProoductRequest updateFlavorRequest
    ){
        log.info("UpdateProductRequest: {} and code {}",
                updateFlavorRequest,
                code);
        return null;
    }

    @PutMapping("/{code}")
    public ProductResponse updateByCode(
            @PathVariable Integer code,
            @RequestBody UpdateProoductRequest updateFlavorRequest
    ){
        log.info("UpdateProductRequest: {} and code {}",
                updateFlavorRequest,
                code);
        return null;
    }

    @DeleteMapping
    public void deleteByCode(
            @PathVariable Integer code
    ){
        log.info("deleteByCode: {}", code);
    }

}
