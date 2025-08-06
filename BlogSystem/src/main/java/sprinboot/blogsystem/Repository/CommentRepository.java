package sprinboot.blogsystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sprinboot.blogsystem.Model.Comment;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Integer> {

    Comment findCommentById(Integer id);

    @Query("select c from Comment c where c.postId =?1")
    List<Comment> getCommentsByPostId(Integer postId);

    @Query("select c from Comment c where c.userId =?1")
    List<Comment> getCommentsByUserId(Integer userId);

    @Query("select c from Comment c where c.userId =?1 and c.postId =?2")
    Comment getCommentByUserIdAndPostId(Integer userId, Integer postId);
}
