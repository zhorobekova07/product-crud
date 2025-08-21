package tentech.productcrud.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tentech.productcrud.dto.ProductRequest;
import tentech.productcrud.dto.ProductResponse;
import tentech.productcrud.entity.Product;
import tentech.productcrud.mapper.ProductMapper;
import tentech.productcrud.repo.ProductRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper  productMapper;

    public ProductResponse createProduct(ProductRequest productRequest) {
        Product product = productMapper.mapToEntity(productRequest);
        productRepository.save(product);
        return productMapper.mapToResponse(product);
    }

    public List<ProductResponse> getAllProducts() {
        List<Product> products = productRepository.findAll();
        return productMapper.mapToList(products);
    }

    public ProductResponse getProductById(Long id) {
        Product product =productRepository.getById(id);
        return productMapper.mapToResponse(product);
    }

    public void deleteProductById(Long id) {
        productRepository.deleteById(id);

    }

}
