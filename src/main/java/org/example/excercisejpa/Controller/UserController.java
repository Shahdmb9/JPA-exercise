package org.example.excercisejpa.Controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.excercisejpa.ApiResponse.ApiResponse;
import org.example.excercisejpa.Model.User;
import org.example.excercisejpa.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public List<User> getUsers() {
        return userService.getUsers();
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors) {
        if(errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("User added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id, @RequestBody @Valid User user, Errors errors) {
        if(errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if(userService.updateUser(id, user)) {
            return ResponseEntity.status(200).body(new ApiResponse("User updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id) {
        if(userService.deleteUser(id)) {
            return ResponseEntity.status(200).body(new ApiResponse("User deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found"));
    }

    @PutMapping("/buy-product/{userid}/{productid}/{merchantid}")
    public ResponseEntity<?> buyProduct(@PathVariable Integer userid,@PathVariable Integer productid,@PathVariable Integer merchantid ) {
        switch(userService.buyproduct(userid,productid,merchantid)){
            case 0:
                    return ResponseEntity.status(400).body(new ApiResponse("product not found"));
            case 1:
                return ResponseEntity.status(400).body(new ApiResponse("merchant not found"));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("User not found"));
            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("merchant Stock not found"));
            case 4:
                return ResponseEntity.status(400).body(new ApiResponse("0 stock for this product"));
            case 5:
                return ResponseEntity.status(400).body(new ApiResponse("Your balance is less than product price"));
            default:
                return ResponseEntity.status(200).body(new ApiResponse("product bought successfully"));
        }

    }

    @PutMapping("/add-balance/{id}/{balance}")
    public ResponseEntity<?> addBalance(@PathVariable Integer id,@PathVariable Integer balance) {
        if(userService.addBalance(id,balance)) {
            return ResponseEntity.status(200).body(new ApiResponse("Balance added successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found"));
    }


    @PutMapping("/price-discount/{userid}/{discount}")
    public ResponseEntity<?> priceDiscount(@PathVariable Integer userid,@PathVariable Integer discount){
        if(discount<0) {
            return ResponseEntity.status(400).body(new ApiResponse("discount must be positive"));
        }
        switch(userService.applyDiscount(userid,discount)){
            case 0:
                return ResponseEntity.status(400).body(new ApiResponse("User not found"));
            case 1:
                return ResponseEntity.status(400).body(new ApiResponse("You dont have permission to apply discount"));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("no products found"));
            default:
                return ResponseEntity.status(200).body(new ApiResponse("discount applied successfully"));
        }

    }

}
