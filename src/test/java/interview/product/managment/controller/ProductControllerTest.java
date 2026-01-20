package interview.product.managment.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import interview.product.managment.entities.ProductEntity;
import interview.product.managment.entities.StockEntity;
import interview.product.managment.service.ProductService;

@ActiveProfiles("test")
@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @Test
    void shouldReturnProductWhenFound() throws Exception {

        ProductEntity product = new ProductEntity();
        product.setSku("SKU-001");
        product.setName("Laptop");
        product.setPrice(new BigDecimal("1200.00"));

        StockEntity stock = new StockEntity();
        stock.setQuantity(10);
        product.setStock(stock);

        Mockito.when(productService.findProductBySku("SKU-001"))
               .thenReturn(product);

        mockMvc.perform(get("/product/SKU-001"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.sku").value("SKU-001"));
    }

    @Test
    void shouldReturn404WhenNotFound() throws Exception {

        Mockito.when(productService.findProductBySku("SKU-111"))
               .thenReturn(null);

        mockMvc.perform(get("/product/SKU-111"))
               .andExpect(status().isNotFound());
    }
}