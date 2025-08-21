package tentech.productcrud.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tentech.productcrud.dto.ProductRequest;
import tentech.productcrud.dto.ProductResponse;
import tentech.productcrud.service.ProductService;

import java.util.List;
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping("/create")
    public ProductResponse createProduct(@RequestBody ProductRequest productRequest) {
        return productService.createProduct(productRequest);
    }

    @PostMapping("/getAll")
    public List<ProductResponse> getAllProducts() {
        return productService.getAllProducts();
    }
    @GetMapping("/getById/{id}")
    public ProductResponse getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }
}
