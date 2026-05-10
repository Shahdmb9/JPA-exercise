package org.example.excercisejpa.Service;


import lombok.RequiredArgsConstructor;
import org.example.excercisejpa.Model.Merchant;
import org.example.excercisejpa.Model.MerchantStock;
import org.example.excercisejpa.Model.Product;
import org.example.excercisejpa.Repository.MerchantStockRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantStockService {

    private final MerchantStockRepository merchantStockRepository;
    private final ProductService productService;
    private final MerchantService merchantService;

    public List<MerchantStock> getMerchantStock(){

        return merchantStockRepository.findAll();
    }

    public int addMerchantStock(MerchantStock merchantStock){
        Product p = productService.findProductById(merchantStock.getProductid());
        Merchant m=merchantService.getMerchant(merchantStock.getMerchantid());
        MerchantStock merchantStock1=getMerchantStock(merchantStock.getId());

        if(p==null){
            return 0;//no product with this id
        }
        if(m==null){
            return 1;//no merchant with this id
        }
        merchantStockRepository.save(merchantStock);
        return 3;
    }

    public int updateMerchantStock(Integer id,MerchantStock merchantStock){
        Product p = productService.findProductById(merchantStock.getProductid());
        Merchant m=merchantService.getMerchant(merchantStock.getMerchantid());
        MerchantStock oldMerchantStock1=merchantStockRepository.getById(id);

        if(p==null){
            return 0;//no product with this id
        }
        if(m==null){
            return 1;//no merchant with this id
        }
        if(oldMerchantStock1==null){
            return 2;
        }
        oldMerchantStock1.setMerchantid(merchantStock.getMerchantid());
        oldMerchantStock1.setStock(merchantStock.getStock());
        oldMerchantStock1.setProductid(merchantStock.getProductid());
        merchantStockRepository.save(oldMerchantStock1);
        return 3;
    }

    public boolean deleteMerchantStock(Integer id){
        MerchantStock merchantStock=merchantStockRepository.getById(id);
        if(merchantStock==null){
            return false;
        }
        merchantStockRepository.delete(merchantStock);
        return true;
    }

    public MerchantStock getMerchantStock(Integer id){
        List<MerchantStock> merchantStocks=getMerchantStock();
        for(MerchantStock merchantStock:merchantStocks){
            if(merchantStock.getId().equals(id)){
                return merchantStock;
            }
        }
        return null;
    }

    public MerchantStock getMerchantStock(Integer productid,Integer merchantid){
        List<MerchantStock> merchantStocks=getMerchantStock();
        for(MerchantStock merchantStock:merchantStocks){
            if(merchantStock.getProductid()== productid && merchantStock.getMerchantid() == (merchantid)){
                return merchantStock;
            }
        }
        return null;
    }

    public int addStock(Integer productid,Integer merchanrid,Integer stock){
        Product p=productService.findProductById(productid);
        if(p==null){
            return 0;
        }
        Merchant m = merchantService.getMerchant(merchanrid);
        if(m==null){
            return 1;
        }
        MerchantStock merchantStock= getMerchantStock(productid,merchanrid);
        if(merchantStock==null){
                 merchantStockRepository.save(new MerchantStock(null,productid, merchanrid, stock));
            }
        else {
            merchantStock.setStock(merchantStock.getStock() + stock);
            merchantStockRepository.save(merchantStock);
        }
        return 2;
    }

    //extra

    public ArrayList<Merchant> getProductMerchant(Integer productId){
        ArrayList<Merchant> merchant=new ArrayList<>();
        List<MerchantStock> merchantStocks=getMerchantStock();
        for(MerchantStock merchantStock:merchantStocks){
            if(merchantStock.getProductid()== productId && merchantStock.getStock()>0){
                merchant.add(merchantService.getMerchant(merchantStock.getMerchantid()));
            }
        }
        return merchant;
    }

}
