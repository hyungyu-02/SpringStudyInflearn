package inflearnstudy.inflearnstudy_spring.service;

import inflearnstudy.inflearnstudy_spring.domain.Product;
import inflearnstudy.inflearnstudy_spring.repository.product.ProductRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Transactional
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Long register(Product product) {
        validateDuplicateProduct(product);
        productRepository.save(product);
        return product.getId();
    }

    private void validateDuplicateProduct(Product product) {
        productRepository.findByName(product.getName()).ifPresent(p -> {
            throw new IllegalStateException("이미 존재하는 상품입니다.");
        });
    }

    public Optional<Product> findOne(Long productId) {
        return productRepository.findById(productId);
    }

    public List<Product> findProducts() {
        return productRepository.findAll();
    }
}
