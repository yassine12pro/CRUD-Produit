package org.example.crudproduitsb.Repository;

import org.example.crudproduitsb.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // méthodes custom si besoin (ex: findByNameContaining)
}
