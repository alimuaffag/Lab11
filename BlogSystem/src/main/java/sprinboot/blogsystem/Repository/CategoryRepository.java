package sprinboot.blogsystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sprinboot.blogsystem.Model.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer> {

    Category findCategoryById(Integer id);

    boolean existsById(Integer id);

    @Query("select c from Category c where c.name = ?1")
    Category getCategoryByName(String name);
}
