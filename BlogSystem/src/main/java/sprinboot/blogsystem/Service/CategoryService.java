package sprinboot.blogsystem.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sprinboot.blogsystem.API.ApiException;
import sprinboot.blogsystem.Model.Category;
import sprinboot.blogsystem.Repository.CategoryRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;


    public List<Category> getAllCategory() {
        return categoryRepository.findAll();
    }

    public void addCategory(Category category) {
        categoryRepository.save(category);
    }

    public void updateCategory(Integer id, Category category) {
        Category oldCategory = categoryRepository.findCategoryById(id);
        if (oldCategory == null) {
            throw new ApiException("Cannot find category with selected ID");
        }

        oldCategory.setName(category.getName());
        categoryRepository.save(oldCategory);
    }

    public void deleteCategory(Integer id) {
        Category category = categoryRepository.findCategoryById(id);
        if (category == null) {
            throw new ApiException("Cannot find category with selected ID");
        }

        categoryRepository.delete(category);
    }

    public Category getCategoryByName(String name){
        Category category = categoryRepository.getCategoryByName(name);
        if (category == null){
            throw new ApiException("Cannot find category with selected name");
        }

        return category;
    }
}
