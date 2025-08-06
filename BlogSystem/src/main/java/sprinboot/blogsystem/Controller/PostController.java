package sprinboot.blogsystem.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import sprinboot.blogsystem.API.ApiResponse;
import sprinboot.blogsystem.Model.Post;
import sprinboot.blogsystem.Service.PostService;

@RestController
@RequestMapping("/api/v1/post")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllPost() {
        return ResponseEntity.status(200).body(postService.getAllPost());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addPost(@Valid @RequestBody Post post, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        postService.addPost(post);
        return ResponseEntity.status(200).body(new ApiResponse("New post added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updatePost(@PathVariable Integer id,
                                        @Valid @RequestBody Post post, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        postService.updatePost(id, post);
        return ResponseEntity.status(200).body(new ApiResponse("Post updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePost(@PathVariable Integer id) {
        postService.deletePost(id);
        return ResponseEntity.status(200).body(new ApiResponse("Post deleted successfully"));
    }

    @GetMapping("/get-all-by-user/{userId}")
    public ResponseEntity<?> getAllPostByUserId(@PathVariable Integer userId) {
        return ResponseEntity.status(200).body(postService.getAllPostByUserId(userId));
    }

    @GetMapping("/get-all-by-category/{categoryId}")
    public ResponseEntity<?> getAllPostByCategoryId(@PathVariable Integer categoryId) {
        return ResponseEntity.status(200).body(postService.getAllPostByCategoryId(categoryId));
    }

    @GetMapping("/get-all-by-title-keyword/{keyword}")
    public ResponseEntity<?> getAllPostsByTitleKeyword(@PathVariable String keyword) {
        return ResponseEntity.status(200).body(postService.getAllPostsByTitleKeyword(keyword));
    }
}