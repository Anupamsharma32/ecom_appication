package com.ecom.ecom_application.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecom.ecom_application.models.User;

@Repository

public interface UserRepository extends JpaRepository<User,Long>{

}
