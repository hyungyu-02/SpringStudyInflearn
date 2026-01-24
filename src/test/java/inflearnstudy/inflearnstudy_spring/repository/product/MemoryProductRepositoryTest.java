package inflearnstudy.inflearnstudy_spring.repository.product;

import inflearnstudy.inflearnstudy_spring.domain.Product;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class MemoryProductRepositoryTest {
    MemoryProductRepository productRepository = new MemoryProductRepository();

    @AfterEach
    public void afterEach() {
        productRepository.clearStore();
    }

    @Test
    @DisplayName("상품 저장 테스트")
    public void save() {
        // given
        Product product = new Product();
        product.setName("product1");

        // when
        productRepository.save(product);
        Product result = productRepository.findById(product.getId()).get();

        // then
        assertThat(result).isEqualTo(product);
    }

}