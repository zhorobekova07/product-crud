package tentech.productcrud.mapper;

import org.springframework.stereotype.Component;
import tentech.productcrud.dto.ProductRequest;
import tentech.productcrud.dto.ProductResponse;
import tentech.productcrud.entity.Product;

import java.util.ArrayList;
import java.util.List;

@Component
public class ProductMapper {

    public ProductResponse mapToResponse(Product product) {
        ProductResponse productResponse = new ProductResponse();
        productResponse.setId(product.getId());
        productResponse.setName(product.getName());
        productResponse.setQuantity(product.getQuantity());
        return productResponse;
    }

    public Product mapToEntity(ProductRequest productRequest) {
        Product product = new Product();
        product.setName(productRequest.getName());
        product.setQuantity(productRequest.getQuantity());
        return product;
    }

    public List<ProductResponse> mapToList(List<Product> products){
        List<ProductResponse> productList = new ArrayList<>();
        for (Product product : products) {
           productList.add(mapToResponse(product));
        }
        return productList;
    }
}
