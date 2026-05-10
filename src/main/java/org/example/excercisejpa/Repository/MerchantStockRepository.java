package org.example.excercisejpa.Repository;

import org.example.excercisejpa.Model.MerchantStock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MerchantStockRepository extends JpaRepository<MerchantStock,Integer> {
}
