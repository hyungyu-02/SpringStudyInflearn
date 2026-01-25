package inflearnstudy.inflearnstudy_spring.repository.post;

import inflearnstudy.inflearnstudy_spring.domain.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataJpaPostRepository extends JpaRepository<Post, Long>, PostRepository {
}
