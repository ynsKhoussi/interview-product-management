package interview.product.managment.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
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
    public ResponseEntity<List<ProductResponse>> findProductsBySkus(@RequestParam("skus") String skus) {
        List<String> skuList = Arrays.asList(skus.split(","));

        List<ProductEntity> products = productService.findProductsBySkus(skuList);

        List<ProductResponse> response = products.stream().map(entity -> ProductResponse.fromEntity(entity)).toList();

        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/product")
    public ResponseEntity<ProductResponse> createProduct(
            @RequestBody ProductEntity product
    ) {
        ProductEntity saved = productService.createProduct(product);
        return ResponseEntity.ok(ProductResponse.fromEntity(saved));
    }
    
    @PutMapping("/product/{sku}")
    public ResponseEntity<ProductResponse> updateProduct(
            @PathVariable String sku,
            @RequestBody ProductEntity product
    ) {
        ProductEntity updated = productService.updateProduct(sku, product);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(ProductResponse.fromEntity(updated));
    }
}