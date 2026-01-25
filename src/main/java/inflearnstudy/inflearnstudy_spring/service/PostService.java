package inflearnstudy.inflearnstudy_spring.service;

import inflearnstudy.inflearnstudy_spring.domain.Post;
import inflearnstudy.inflearnstudy_spring.repository.post.PostRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Transactional
public class PostService {
    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public Long write(Post post) {
        postRepository.save(post);
        return post.getId();
    }

    public Optional<Post> findOne(Long id) {
        return postRepository.findById(id);
    }

    public List<Post> findAll() {
        return postRepository.findAll();
    }
}
