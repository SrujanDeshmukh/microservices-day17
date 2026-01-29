package com.example.testingdemo.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.testingdemo.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
