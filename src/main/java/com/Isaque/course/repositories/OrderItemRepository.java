package com.Isaque.course.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Isaque.course.entities.OrderItem;
import com.Isaque.course.entities.pk.OrderItemPK;

public interface OrderItemRepository extends JpaRepository<OrderItem,OrderItemPK>{

	

}
