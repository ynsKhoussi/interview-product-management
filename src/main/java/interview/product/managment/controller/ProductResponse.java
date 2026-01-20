package interview.product.managment.controller;

import java.math.BigDecimal;

import interview.product.managment.entities.ProductEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ProductResponse {

    private String sku;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stock;

    public static ProductResponse fromEntity(ProductEntity entity) {
        return new ProductResponse(
                entity.getSku(),
                entity.getName(),
                entity.getDescription() != null ? entity.getDescription() : "",
                entity.getPrice(),
                entity.getStock() != null ? entity.getStock().getQuantity() : 0
        );
    }
}