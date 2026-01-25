package inflearnstudy.inflearnstudy_spring.controller;

import inflearnstudy.inflearnstudy_spring.domain.Post;
import inflearnstudy.inflearnstudy_spring.service.PostService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/posts")
public class PostController {
    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("")
    public String list(Model model) {
        List<Post> posts = postService.findAll();
        model.addAttribute("posts", posts);
        return "posts/postList";
    }

    @GetMapping("/new")
    public String writeForm() {
        return "posts/writePostForm";
    }

    @PostMapping("/new")
    public String write(PostForm form) {
        Post post = new Post();
        post.setTitle(form.getTitle());
        post.setContent(form.getContent());

        postService.write(post);

        return "redirect:/";
    }
}
