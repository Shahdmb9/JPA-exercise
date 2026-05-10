package org.example.excercisejpa.Service;

import lombok.RequiredArgsConstructor;
import org.example.excercisejpa.Model.Merchant;
import org.example.excercisejpa.Repository.MerchantRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantService {

    private final MerchantRepository merchantRepository;


    public List<Merchant> getMerchants(){
        return merchantRepository.findAll();
    }

    public boolean addMerchant(Merchant merchant){
        merchantRepository.save(merchant);
        return true;
    }

    public boolean updateMerchant(Integer id,Merchant merchant){
        Merchant oldMerchant = merchantRepository.getById(id);
        if(oldMerchant==null){
            return false;
        }
       oldMerchant.setName(merchant.getName());
        merchantRepository.save(oldMerchant);
        return true;
    }

    public boolean deleteMerchant(Integer id){
        Merchant merchant = merchantRepository.getById(id);
        if(merchant==null){
            return false;
        }
        merchantRepository.delete(merchant);
        return true;
    }

    public Merchant getMerchant(Integer id){
        List<Merchant> merchants = merchantRepository.findAll();
        for(Merchant m:merchants){
            if(m.getId() == id){
                return m;
            }
        }
        return null;
    }



}
