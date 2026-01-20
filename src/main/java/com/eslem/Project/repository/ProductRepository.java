package com.eslem.Project.repository;

import com.eslem.Project.Entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // İleride "Stokta olanları getir" gibi metodlar yazabiliriz
}
