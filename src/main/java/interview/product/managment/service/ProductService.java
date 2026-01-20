package interview.product.managment.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import interview.product.managment.controller.ProductRequest;
import interview.product.managment.entities.ProductEntity;
import interview.product.managment.entities.ProductRepository;
import interview.product.managment.entities.StockEntity;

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
    //adding controllers,
    public ProductEntity createProduct(ProductRequest request) {
    	if (productRepository.existsBySku(request.getSku())) {
            throw new IllegalArgumentException("SKU already exists");
        }
    	ProductEntity product = new ProductEntity();
        product.setSku(request.getSku());
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        if (request.getStock() != null) {
            StockEntity stock = new StockEntity();
            stock.setQuantity(request.getStock());
            product.setStock(stock);
        }

        return productRepository.save(product);
    }
    
    public ProductEntity updateProduct(String sku, ProductRequest request) {

    	ProductEntity product = productRepository.findBySku(sku);
        if (product == null) {
            return null;
        }

        if (request.getName() != null) {
            product.setName(request.getName());
        }

        if (request.getDescription() != null) {
            product.setDescription(request.getDescription());
        }

        if (request.getPrice() != null) {
            product.setPrice(request.getPrice());
        }

        if (request.getStock() != null) {
        	StockEntity stock = new StockEntity();
            stock.setQuantity(request.getStock());
            product.setStock(stock);
        }

        return productRepository.save(product);
    }
    
    public List<ProductEntity> searchProducts(String name, String description) {

        if (name != null && description != null) {
            return productRepository.findByNameContainingIgnoreCaseAndDescriptionContainingIgnoreCase(name, description);
        }

        if (name != null) {
            return productRepository.findByNameContainingIgnoreCase(name);
        }

        if (description != null) {
            return productRepository.findByDescriptionContainingIgnoreCase(description);
        }

        return List.of();
    }
    
    
    
}