package inflearnstudy.inflearnstudy_spring.service;

import inflearnstudy.inflearnstudy_spring.domain.Product;
import inflearnstudy.inflearnstudy_spring.repository.product.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@Transactional
public class ProductServiceIntegrationTest {
    @Autowired ProductService productService;
    @Autowired ProductRepository productRepository;

    @Test
    @DisplayName("상품 저장 및 조회 테스트")
    void register() {
        // given
        Product product = new Product();
        product.setName("product1");
        product.setPrice(100000);

        // when
        Long savedId = productService.register(product);

        // then
        Product findProduct = productService.findOne(savedId).get();
        assertThat(findProduct).isEqualTo(product);
    }

    @Test
    @DisplayName("상품 중복 저장 예외 테스트")
    void registerException() {
        // given
        Product product1 = new Product();
        product1.setName("prod");

        Product product2 = new Product();
        product2.setName("prod");

        // when
        productService.register(product1);

        // then
        IllegalStateException e = assertThrows(IllegalStateException.class, () -> productService.register(product2));
        assertThat(e.getMessage()).isEqualTo("이미 존재하는 상품입니다.");
    }

}
