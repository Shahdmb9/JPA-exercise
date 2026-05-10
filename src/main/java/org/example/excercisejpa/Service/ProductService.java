package org.example.excercisejpa.Service;


import lombok.RequiredArgsConstructor;

import org.example.excercisejpa.Model.Category;
import org.example.excercisejpa.Model.Product;
import org.example.excercisejpa.Repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

   private final ProductRepository productRepository;
   private final CategoryService categoryService;

    public List<Product> getProducts(){

        return productRepository.findAll();
    }

    public Integer addProduct(Product product) {
        if (!categoryExists(product.getCategorylD()))
            return 0;//no category with this id

        productRepository.save(product);
        return 1;
    }

    public Boolean categoryExists(Integer id){
        for(Category category:categoryService.getCategories()){
            if(category.getId() == id){
                return true;
            }
        }
        return false;
    }

    public Product findProductById(Integer id){
        List<Product> products= productRepository.findAll();
        for(Product p:products){
            if(p.getId() == id){
                return p;
            }
        }
        return null;
    }

    public int updateProduct(Integer id,Product product){
        Product p=productRepository.getById(id);

        if(!categoryExists(product.getCategorylD()))
            return 0;//no category with this id

        if(p==null)
            return 1;//no product with this id

        p.setName(product.getName());
        p.setCategorylD(product.getCategorylD());
        p.setPrice(product.getPrice());
        productRepository.save(p);
        return 2;
    }

    public boolean deleteProduct(Integer id){
        Product product=productRepository.getById(id);
        if(product==null)
            return false;
        productRepository.deleteById(id);
        return true;
    }


//    //extra

    public List<Product> getProductsByCategory(String category){
        List<Product> productsByCategory=new ArrayList<>();
        Category category1=categoryService.getCategoryByName(category);
        if(category1==null)
            return null;
        List<Product> products=getProducts();
        for(Product p:products){
            if(p.getCategorylD() == category1.getId())
                productsByCategory.add(p);
        }
        return productsByCategory;
    }

//
    public ArrayList<Product> getProductsByPrice(Double minPrice,Double maxPrice){
        ArrayList<Product> productsByPrice=new ArrayList<>();
        List<Product> products=getProducts();
        for(Product p:products){
            if(p.getPrice()>=minPrice&&p.getPrice()<=maxPrice)
                productsByPrice.add(p);
        }
        return productsByPrice;
    }
    public List<Product> sortProductsFromCheapToExpensive(){
        List<Product> sortedProducts = getProducts();
        if(sortedProducts.isEmpty())
            return null;

        Collections.sort(sortedProducts, Comparator.comparingDouble(Product::getPrice));
        return sortedProducts;
    }

    public List<Product> sortProductsFromExpensiveToCheap(){
        List<Product> sortedProducts = getProducts();

        if(sortedProducts.isEmpty())
            return null;
        Collections.sort(sortedProducts, Comparator.comparingDouble(Product::getPrice).reversed());
        return sortedProducts;
    }

    public List<Product> mostThreeSalesInCategory(String category){
        List<Product> sortedProducts = getProductsByCategory(category);
        if(sortedProducts==null)
            return null;
        Collections.sort(sortedProducts, Comparator.comparingInt(Product::getSalescount).reversed());
        return sortedProducts.subList(0, Math.min(3, sortedProducts.size()));

    }



}
