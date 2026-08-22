package com.Isaque.course.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Isaque.course.entities.User;

public interface UserRepository extends JpaRepository<User,Long>{

	

}
