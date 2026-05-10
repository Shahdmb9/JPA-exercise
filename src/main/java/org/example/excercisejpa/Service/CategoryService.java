package org.example.excercisejpa.Service;


import lombok.RequiredArgsConstructor;
import org.example.excercisejpa.Model.Category;
import org.example.excercisejpa.Repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

     private final CategoryRepository categoryRepository;


    public List<Category> getCategories() {

        return categoryRepository.findAll() ;
    }

    public Boolean addCategory(Category category) {
        categoryRepository.save(category);
        return true;
    }

    public Boolean removeCategory(Integer id) {
        Category category = categoryRepository.getById(id);
        if(category != null){
            categoryRepository.delete(category);
            return true;
        }
        return false;
    }

    public Boolean updateCategory(Integer id,Category category) {
        Category oldcategory = categoryRepository.getById(id);
        if(oldcategory == null){
            return false;
        }
        oldcategory.setName(category.getName());
        categoryRepository.save(oldcategory);
        return true;
    }

    //extra
    public Category getCategoryByName(String name) {
        List<Category> categories=getCategories();
        for (Category category : categories) {
            if(category.getName().equalsIgnoreCase(name)){
                return category;
            }
        }
        return null;
    }

}
