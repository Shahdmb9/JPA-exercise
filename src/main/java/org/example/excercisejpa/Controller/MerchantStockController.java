package org.example.excercisejpa.Controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.excercisejpa.ApiResponse.ApiResponse;
import org.example.excercisejpa.Model.MerchantStock;
import org.example.excercisejpa.Service.MerchantStockService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/merchantstock")
public class MerchantStockController {
    private final MerchantStockService merchantStockService;

    @GetMapping("/get")
    public List<MerchantStock> getAllMerchants() {

        return merchantStockService.getMerchantStock();
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchant(@RequestBody @Valid MerchantStock merchantStock, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if(merchantStock.getStock()<10)
            return ResponseEntity.status(400).body(new ApiResponse("Merchant stock must be more than 10"));

        switch (merchantStockService.addMerchantStock(merchantStock)) {
            case 0:
                return ResponseEntity.status(400).body(new ApiResponse("No product with this id"));
            case 1:
                return ResponseEntity.status(400).body(new ApiResponse("No merchant with this id"));
            default:
                return ResponseEntity.status(200).body(new ApiResponse("Merchant stock added successfully"));
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?>  updateMerchant(@PathVariable Integer id,@RequestBody @Valid MerchantStock merchantStock, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if(merchantStock.getStock()<10)
            return ResponseEntity.status(400).body(new ApiResponse("merchantStock stock must be more than 10"));

        switch (merchantStockService.updateMerchantStock(id,merchantStock)) {
            case 0:
                return ResponseEntity.status(400).body(new ApiResponse("No product with this id"));
            case 1:
                return ResponseEntity.status(400).body(new ApiResponse("No merchant with this id"));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("No merchantStock with this id"));
            default:
                return ResponseEntity.status(200).body(new ApiResponse("Merchant stock updated successfully"));
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchant(@PathVariable Integer id) {
        if(merchantStockService.deleteMerchantStock(id))
            return ResponseEntity.status(200).body(new ApiResponse("Merchant deleted successfully"));
        return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
    }

    @PutMapping("/add-stock/{productid}/{merchantid}/{stock}")
    public ResponseEntity<?> addStock(@PathVariable Integer productid,@PathVariable Integer merchantid,@PathVariable Integer stock) {
        switch (merchantStockService.addStock(productid,merchantid,stock)){
            case 0:
                return ResponseEntity.status(400).body(new ApiResponse("product not exists"));
            case 1:
                return ResponseEntity.status(400).body(new ApiResponse("Merchant not exists"));
            default:
                return ResponseEntity.status(400).body(new ApiResponse("Merchant stock added successfully"));
        }
    }

    //extra
    @GetMapping("/get-Product-merchant/{id}")
    public ResponseEntity<?> getProductMerchant(@PathVariable Integer id){
        if(merchantStockService.getProductMerchant(id).isEmpty())
            return ResponseEntity.status(400).body(new ApiResponse("No merchant provide this product"));
        return ResponseEntity.status(200).body(merchantStockService.getProductMerchant(id));
    }
}
