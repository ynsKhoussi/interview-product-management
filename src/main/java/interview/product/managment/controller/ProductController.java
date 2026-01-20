package interview.product.managment.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import interview.product.managment.entities.ProductEntity;
import interview.product.managment.service.ProductService;


@RestController
public class ProductController {


	 @Autowired
	 private ProductService productService;

    @GetMapping(value = "/product/{sku}")
    public ResponseEntity<ProductResponse> findProductsBySku( @PathVariable("sku") String sku) {
    	ProductEntity product = productService.findProductBySku(sku);

        if (product == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(ProductResponse.fromEntity(product));
    }

    @GetMapping(value = "/products")
    public List<ProductResponse> findProductsBySkus(@RequestParam("skus") List<String> skus) {
    	
        List<ProductEntity> products = productService.findProductsBySkus(skus);

        return products.stream().map(entity -> ProductResponse.fromEntity(entity)).toList();

    }
    // add a dto to insert
    @PostMapping("/product")
    public ResponseEntity<?> createProduct(@RequestBody ProductRequest request) {
        try {
            ProductEntity saved = productService.createProduct(request);
            return ResponseEntity.ok(ProductResponse.fromEntity(saved));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(409).body(e.getMessage());    
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Product could not be saved");
        }
    }
    
    @PatchMapping("/product/{sku}")
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable String sku, @RequestBody ProductRequest request) {
    	
        ProductEntity updated = productService.updateProduct(sku, request);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(ProductResponse.fromEntity(updated));
    }
    
    @GetMapping("/products/search")
    public List<ProductResponse> searchProducts(@RequestParam(required = false) String name, @RequestParam(required = false) String description) {
        return productService.searchProducts(name, description).stream().map(entity -> ProductResponse.fromEntity(entity)).toList();
    }
}