package sprinboot.blogsystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sprinboot.blogsystem.Model.Post;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Integer> {

    Post findPostById(Integer id);

    boolean existsById(Integer id);

    @Query("select p from Post p where p.userId=?1")
    List<Post> getAllPostByUserId(Integer userId);

    @Query("select p from Post p where p.categoryId=?1")
    List<Post> getAllPostByCategoryId(Integer categoryId);

    @Query("select p from Post p where lower(p.title) like lower(concat('%', ?1, '%'))")
    List<Post> getAllPostsByTitleKeyword(String keyword);
}
