package com.Isaque.course.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Isaque.course.entities.Product;

public interface ProductRepository extends JpaRepository<Product,Long>{

	

}
