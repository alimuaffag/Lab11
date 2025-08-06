package sprinboot.blogsystem.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sprinboot.blogsystem.API.ApiException;
import sprinboot.blogsystem.Model.Category;
import sprinboot.blogsystem.Model.Comment;
import sprinboot.blogsystem.Model.Post;
import sprinboot.blogsystem.Model.User;
import sprinboot.blogsystem.Repository.CommentRepository;
import sprinboot.blogsystem.Repository.PostRepository;
import sprinboot.blogsystem.Repository.UserRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public List<Comment> getAllComment() {
        return commentRepository.findAll();
    }

    public void addComment(Comment comment) {

        // to check if user exist before adding new comment belong user
        boolean user = userRepository.existsById(comment.getUserId());
        if (!user) {
            throw new ApiException("User ID not exist");
        }

        // to check if post exist before adding new comment belong it
        boolean post = postRepository.existsById(comment.getPostId());
        if (!post) {
            throw new ApiException("Post ID not exist");
        }

        comment.setCommentDate(LocalDate.now());
        commentRepository.save(comment);
    }

    public void updateComment(Integer id, Comment comment) {
        Comment oldComment = commentRepository.findCommentById(id);
        if (oldComment == null) {
            throw new ApiException("Cannot find comment with selected ID");
        }

        // to check if user exist before updating comment belong user
        boolean user = userRepository.existsById(comment.getUserId());
        if (!user) {
            throw new ApiException("User ID not exist");
        }

        // to check if post exist before updating comment belong it
        boolean post = postRepository.existsById(comment.getPostId());
        if (!post) {
            throw new ApiException("Post ID not exist");
        }

        oldComment.setUserId(comment.getUserId());
        oldComment.setPostId(comment.getPostId());
        oldComment.setContent(comment.getContent());
        oldComment.setCommentDate(LocalDate.now());
        commentRepository.save(oldComment);
    }

    public void deleteComment(Integer id) {
        Comment comment = commentRepository.findCommentById(id);
        if (comment == null) {
            throw new ApiException("Cannot find comment with selected ID");
        }

        commentRepository.delete(comment);
    }

    public List<Comment> getCommentsByPostId(Integer postId) {
        List<Comment> comments = commentRepository.getCommentsByPostId(postId);
        if (comments.isEmpty()) {
            throw new ApiException("Cannot find comment related to selected post ID");
        }

        return comments;
    }

    public List<Comment> getCommentsByUserId(Integer userId) {
        List<Comment> comments = commentRepository.getCommentsByUserId(userId);
        if (comments.isEmpty()) {
            throw new ApiException("Cannot find comment related to selected user ID");
        }

        return comments;
    }

    public Comment getCommentByUserIdAndPostId(Integer userId, Integer postId){
        Comment comment = commentRepository.getCommentByUserIdAndPostId(userId,postId);
        if (comment == null){
            throw new ApiException("Cannot find comment related to selected information's");
        }

        return comment;
    }
}
