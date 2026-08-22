package com.Isaque.course.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Isaque.course.entities.Order;

public interface OrderRepository extends JpaRepository<Order,Long>{

	

}
