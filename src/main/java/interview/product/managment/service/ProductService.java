package interview.product.managment.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import interview.product.managment.entities.ProductEntity;
import interview.product.managment.entities.ProductRepository;

@Service
public class ProductService {

	@Autowired
    private ProductRepository productRepository;

    public ProductEntity findProductBySku(String sku) {

        ProductEntity product = productRepository.findBySku(sku);
        return product;
    }
    
    public List<ProductEntity> findProductsBySkus(List<String> skus) {
        return productRepository.findBySkuIn(skus);
    }
    
    public ProductEntity createProduct(ProductEntity product) {
        return productRepository.save(product);
    }
    
    public ProductEntity updateProduct(String sku, ProductEntity input) {

        ProductEntity product = productRepository.findBySku(sku);
        if (product == null) {
            return null;
        }

        if (input.getName() != null) {
            product.setName(input.getName());
        }

        if (input.getDescription() != null) {
            product.setDescription(input.getDescription());
        }

        if (input.getPrice() != null) {
            product.setPrice(input.getPrice());
        }

        if (input.getStock() != null) {
            product.setStock(input.getStock());
        }

        return productRepository.save(product);
    }
}