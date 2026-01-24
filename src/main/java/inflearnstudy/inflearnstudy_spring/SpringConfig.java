package inflearnstudy.inflearnstudy_spring;

import inflearnstudy.inflearnstudy_spring.aop.TimeTraceAop;
import inflearnstudy.inflearnstudy_spring.repository.*;
import inflearnstudy.inflearnstudy_spring.repository.product.ProductRepository;
import inflearnstudy.inflearnstudy_spring.service.MemberService;
import inflearnstudy.inflearnstudy_spring.service.ProductService;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class SpringConfig {

    private final MemberRepository memberRepository;
    private final ProductRepository productRepository;

    @Autowired
    public SpringConfig(MemberRepository memberRepository, ProductRepository productRepository) {
        this.memberRepository = memberRepository;
        this.productRepository = productRepository;
    }

    @Bean
    public MemberService memberService() {
        return new MemberService(memberRepository);
    }

    @Bean
    public ProductService productService() {
        return new ProductService(productRepository);
    }

//    @Bean
//    public TimeTraceAop timeTraceAop() { // 이건 그냥 컴포넌트 스캔 방식으로 하겠음
//        return new TimeTraceAop();
//    }

//    private EntityManager em;
//
//    @Autowired
//    public SpringConfig(EntityManager em) {
//        this.em = em;
//    }

//    @Bean
//    public MemberRepository memberRepository() {
////        return new MemoryMemberRepository();
////        return new JdbcMemberRepository(dataSource);
////        return new JdbcTemplateMemberRepository(dataSource);
////        return new JpaMemberRepository(em);
//    }
}
