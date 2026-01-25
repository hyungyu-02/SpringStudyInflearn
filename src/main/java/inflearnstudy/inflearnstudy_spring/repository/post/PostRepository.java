package inflearnstudy.inflearnstudy_spring.repository.post;

import inflearnstudy.inflearnstudy_spring.domain.Post;

import java.util.List;
import java.util.Optional;

public interface PostRepository {
    Post save(Post post);
    Optional<Post> findById(Long id);
    List<Post> findAll();
}
