package sprinboot.blogsystem.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import sprinboot.blogsystem.API.ApiResponse;
import sprinboot.blogsystem.Model.Comment;
import sprinboot.blogsystem.Service.CommentService;

@RestController
@RequestMapping("/api/v1/comment")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllComment() {
        return ResponseEntity.status(200).body(commentService.getAllComment());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addComment(@Valid @RequestBody Comment comment, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        commentService.addComment(comment);
        return ResponseEntity.status(200).body(new ApiResponse("New comment added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateComment(@PathVariable Integer id,
                                           @Valid @RequestBody Comment comment, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        commentService.updateComment(id, comment);
        return ResponseEntity.status(200).body(new ApiResponse("Comment updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteComment(@PathVariable Integer id) {
        commentService.deleteComment(id);
        return ResponseEntity.status(200).body(new ApiResponse("Comment deleted successfully"));
    }

    @GetMapping("/by-post/{postId}")
    public ResponseEntity<?> getAllCommentsByPostId(@PathVariable Integer postId) {
        return ResponseEntity.status(200).body(commentService.getCommentsByPostId(postId));
    }

    @GetMapping("/by-user/{userId}")
    public ResponseEntity<?> getAllCommentsByUserId(@PathVariable Integer userId) {
        return ResponseEntity.status(200).body(commentService.getCommentsByPostId(userId));
    }

    @GetMapping("/by-user-and-post/{userId}/{postId}")
    public ResponseEntity<?> getCommentByUserIdAndPostId(@PathVariable Integer userId, @PathVariable Integer postId) {
        return ResponseEntity.status(200).body(commentService.getCommentByUserIdAndPostId(userId, postId));
    }
}
