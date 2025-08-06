package sprinboot.blogsystem.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sprinboot.blogsystem.API.ApiException;
import sprinboot.blogsystem.Model.Post;
import sprinboot.blogsystem.Repository.CategoryRepository;
import sprinboot.blogsystem.Repository.PostRepository;
import sprinboot.blogsystem.Repository.UserRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public List<Post> getAllPost() {
        return postRepository.findAll();
    }

    public void addPost(Post post) {

        // to check if category exist before adding new post belong it
        boolean category = categoryRepository.existsById(post.getCategoryId());
        if (!category) {
            throw new ApiException("Category ID not exist");
        }

        // to check if user exist before adding new comment belong user
        boolean user = userRepository.existsById(post.getUserId());
        if (!user) {
            throw new ApiException("User ID not exist");
        }

        post.setPublishDate(LocalDate.now());
        postRepository.save(post);
    }

    public void updatePost(Integer id, Post post) {
        Post oldPost = postRepository.findPostById(id);
        if (oldPost == null) {
            throw new ApiException("Cannot find post with selected ID");
        }

        // to check if category exist before updating post to unexist category
        boolean category = categoryRepository.existsById(post.getCategoryId());
        if (!category) {
            throw new ApiException("Category ID not exist");
        }

        // to check if user exist before updating comment belong user
        boolean user = userRepository.existsById(post.getUserId());
        if (!user) {
            throw new ApiException("User ID not exist");
        }

        oldPost.setCategoryId(post.getCategoryId());
        oldPost.setTitle(post.getTitle());
        oldPost.setContent(post.getContent());
        oldPost.setUserId(post.getUserId());
        oldPost.setPublishDate(LocalDate.now());
        postRepository.save(oldPost);
    }

    public void deletePost(Integer id) {
        Post post = postRepository.findPostById(id);
        if (post == null) {
            throw new ApiException("Cannot find post with selected ID");
        }

        postRepository.delete(post);
    }

    public List<Post> getAllPostByUserId(Integer userId) {
        List<Post> posts = postRepository.getAllPostByUserId(userId);
        if (posts.isEmpty()) {
            throw new ApiException("Cannot find post related to selected user ID");
        }

        return posts;
    }

    public List<Post> getAllPostByCategoryId(Integer categoryId) {
        List<Post> posts = postRepository.getAllPostByCategoryId(categoryId);
        if (posts.isEmpty()) {
            throw new ApiException("Cannot find post related to selected category ID");
        }

        return posts;
    }

    public List<Post> getAllPostsByTitleKeyword(String keyword) {
        List<Post> posts = postRepository.getAllPostsByTitleKeyword(keyword);
        if (posts.isEmpty()) {
            throw new ApiException("Cannot find post related to selected title keyword");
        }

        return posts;
    }
}
