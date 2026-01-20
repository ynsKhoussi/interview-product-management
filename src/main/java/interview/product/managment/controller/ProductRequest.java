package interview.product.managment.controller;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ProductRequest {

    private String sku;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stock;

}