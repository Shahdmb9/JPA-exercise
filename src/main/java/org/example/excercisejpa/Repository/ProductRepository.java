package org.example.excercisejpa.Repository;

import org.example.excercisejpa.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Integer> {
}
