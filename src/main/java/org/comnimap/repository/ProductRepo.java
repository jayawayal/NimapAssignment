package org.comnimap.repository;

import org.comnimap.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product,Integer>{

}
