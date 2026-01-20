package interview.product.managment;

import java.math.BigDecimal;
import java.time.ZonedDateTime;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

import interview.product.managment.entities.ProductEntity;
import interview.product.managment.entities.ProductRepository;
import interview.product.managment.entities.StockEntity;

@SpringBootApplication
public class InterviewProductManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(InterviewProductManagementApplication.class, args);
	}
	
	@Bean
	@Profile("!test")
	CommandLineRunner loadData(ProductRepository productRepository) {
        return args -> {
            ZonedDateTime now = ZonedDateTime.now();

            // Product with stock
            ProductEntity p1 = new ProductEntity("SKU-001","Laptop","Gaming laptop",new BigDecimal("1200.00"), now, now, null);

            StockEntity s1 = new StockEntity();
            s1.setQuantity(10);

            p1.setStock(s1);  
            productRepository.save(p1);

            ProductEntity p2 = new ProductEntity( "SKU-002","Mouse", "Wireless mouse",new BigDecimal("25.99"),now, now,null);

            productRepository.save(p2);
        };
	}

}
