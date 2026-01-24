package inflearnstudy.inflearnstudy_spring.service;

import inflearnstudy.inflearnstudy_spring.domain.Product;
import inflearnstudy.inflearnstudy_spring.repository.product.MemoryProductRepository;
import org.junit.jupiter.api.*;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;


class ProductServiceTest {

    ProductService productService;
    MemoryProductRepository productRepository;

    @BeforeEach
    public void beforeEach() {
        productRepository = new MemoryProductRepository();
        productService = new ProductService(productRepository);
    }

    @AfterEach
    public void afterEach() {
        productRepository.clearStore();
    }

    @Test
    @DisplayName("상품 저장 및 조회 테스트")
    void register() {
        // given
        Product product = new Product();
        product.setName("product1");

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
        IllegalStateException e = assertThrows(IllegalStateException.class, () -> productService.register(product2));

        // then
        assertThat(e.getMessage()).isEqualTo("이미 존재하는 상품입니다.");
    }

}