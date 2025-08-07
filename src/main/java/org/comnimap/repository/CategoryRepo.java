package org.comnimap.repository;

import org.comnimap.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

public interface CategoryRepo extends JpaRepository<Category,Integer>{

}
