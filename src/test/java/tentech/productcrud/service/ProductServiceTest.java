package tentech.productcrud.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import tentech.productcrud.dto.ProductRequest;
import tentech.productcrud.dto.ProductResponse;
import tentech.productcrud.entity.Product;
import tentech.productcrud.mapper.ProductMapper;
import tentech.productcrud.repo.ProductRepository;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductMapper productMapper;

    @InjectMocks
    private ProductService productService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }
    @Test
    void testCreateProduct() {
        // Данные для теста
        ProductRequest request = new ProductRequest();
        request.setName("Apple");
        request.setQuantity(20);

        Product productEntity = new Product();
        productEntity.setName("Apple");
        productEntity.setQuantity(20);

        ProductResponse response = new ProductResponse();
        response.setName("Apple");
        response.setQuantity(20);

        // Настройка моков
        when(productMapper.mapToEntity(request)).thenReturn(productEntity);
        when(productMapper.mapToResponse(productEntity)).thenReturn(response);

        // Вызов метода
        ProductResponse result = productService.createProduct(request);

        // Проверки
        assertNotNull(result);
        assertEquals("Apple", result.getName());
        assertEquals(20, result.getQuantity());

        verify(productMapper).mapToEntity(request);
        verify(productRepository).save(productEntity);
        verify(productMapper).mapToResponse(productEntity);
    }

    @Test
    void testGetAllProducts() {
        Product product1 = new Product(1L, "Apple", 10);
        Product product2 = new Product(2L, "Banana", 20);
        List<Product> productList = Arrays.asList(product1, product2);

        List<ProductResponse> responseList = Arrays.asList(
                new ProductResponse(1L, "Apple", 10),
                new ProductResponse(2L, "Banana", 20)
        );

        when(productRepository.findAll()).thenReturn(productList);
        when(productMapper.mapToList(productList)).thenReturn(responseList);

        List<ProductResponse> responses = productService.getAllProducts();

        assertEquals(2, responses.size());
        assertEquals("Apple", responses.get(0).getName());
        assertEquals("Banana", responses.get(1).getName());

        verify(productRepository, times(1)).findAll();
        verify(productMapper, times(1)).mapToList(productList);
    }

    @Test
    void testGetProductById() {
        Product product = new Product(1L, "Orange", 15);
        ProductResponse response = new ProductResponse(1L, "Orange", 15);

        when(productRepository.getById(1L)).thenReturn(product);
        when(productMapper.mapToResponse(product)).thenReturn(response);

        ProductResponse result = productService.getProductById(1L);

        assertNotNull(result);
        assertEquals("Orange", result.getName());
        assertEquals(15, result.getQuantity());

        verify(productRepository, times(1)).getById(1L);
        verify(productMapper, times(1)).mapToResponse(product);
    }

    @Test
    void testDeleteProductById() {
        doNothing().when(productRepository).deleteById(1L);

        productService.deleteProductById(1L);

        verify(productRepository, times(1)).deleteById(1L);
    }
}
