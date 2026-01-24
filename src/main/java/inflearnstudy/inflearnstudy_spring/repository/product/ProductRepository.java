package inflearnstudy.inflearnstudy_spring.repository.product;

import inflearnstudy.inflearnstudy_spring.domain.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    Product save(Product product);
    Optional<Product> findById(Long id);
    Optional<Product> findByName(String name);
    List<Product> findAll();
}
