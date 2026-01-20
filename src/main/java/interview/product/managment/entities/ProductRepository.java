package interview.product.managment.entities;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<ProductEntity, String> {

  //  @Query("SELECT p FROM ProductEntity p WHERE p.sku = :sku")
    ProductEntity findBySku(@Param("sku") String value);
    
   // @Query("SELECT p FROM ProductEntity p WHERE p.sku IN :skus")
    List<ProductEntity> findBySkuIn(@Param("skus") List<String> skus);
    
    boolean existsBySku(String sku);

    List<ProductEntity> findByNameContainingIgnoreCase(String name);

    List<ProductEntity> findByDescriptionContainingIgnoreCase(String description);

    List<ProductEntity> findByNameContainingIgnoreCaseAndDescriptionContainingIgnoreCase(String name, String description);
}
