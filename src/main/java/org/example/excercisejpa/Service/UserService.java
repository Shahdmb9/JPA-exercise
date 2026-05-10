package org.example.excercisejpa.Service;


import lombok.RequiredArgsConstructor;
import org.example.excercisejpa.Model.Merchant;
import org.example.excercisejpa.Model.MerchantStock;
import org.example.excercisejpa.Model.Product;
import org.example.excercisejpa.Model.User;
import org.example.excercisejpa.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final MerchantService merchantService;
    private final ProductService productService;
    private final MerchantStockService merchantStockService;

    public List<User> getUsers() {

        return userRepository.findAll();
    }

    public void addUser(User user) {
       userRepository.save(user);
    }

    public boolean updateUser(Integer id,User user) {
        User olduser=userRepository.getById(id);

        if(olduser==null){
            return false;
        }
        olduser.setName(user.getName());
        olduser.setEmail(user.getEmail());
        olduser.setBalance(user.getBalance());
        olduser.setRole(user.getRole());
        olduser.setBalance(user.getBalance());
        userRepository.save(olduser);
        return true;
    }


    public boolean deleteUser(Integer id) {
        User user=userRepository.getById(id);

        if(user==null){
            return false;
        }
        userRepository.delete(user);
        return true;
    }

    public User getUser(Integer id) {
        List<User> users=getUsers();
        for (User u : users) {
            if(u.getId().equals(id)) {
                return u;
            }
        }
        return null;
    }

    public int buyproduct(Integer userid,Integer productid,Integer merchantid) {
        Product p=productService.findProductById(productid);

        if(p==null) {
            return 0;
        }

        Merchant m =merchantService.getMerchant(merchantid);
        if(m==null) {
            return 1;
        }

        User user=getUser(userid);
        if(user==null) {
            return 2;
        }

        MerchantStock merchantStock=merchantStockService.getMerchantStock(productid,merchantid);
        if(merchantStock==null) {
            return 3;
        }
        if(merchantStock.getStock()==0)
            return 4;
        if(user.getBalance()<p.getPrice())
            return 5;
        merchantStock.setStock(merchantStock.getStock()-1);
        p.setSalescount(p.getSalescount()+1);//new attrbute
        user.setBalance(user.getBalance()-p.getPrice());
        merchantStockService.updateMerchantStock(merchantStock.getId(),merchantStock);
        userRepository.save(user);
        productService.updateProduct(p.getId(),p);

        return 6;
    }

    public boolean addBalance(Integer userid,Integer price) {
        User user=getUser(userid);
        if(user==null) {
            return false;
        }
        user.setBalance(user.getBalance()+price);
        userRepository.save(user);
        return true;
    }



    public int applyDiscount(Integer userid,int discount){
        User user=getUser(userid);
        if(user==null) {
            return 0;
        }
        if(!user.getRole().equalsIgnoreCase("admin")) {
            return 1;
        }

        if(productService.getProducts().isEmpty())
            return 2;

        for(Product p:productService.getProducts()){
            Integer newPrice=p.getPrice()*discount/100;
            p.setPrice(p.getPrice()-newPrice);
            productService.updateProduct(p.getId(),p);
        }
        return 4;
    }




}
