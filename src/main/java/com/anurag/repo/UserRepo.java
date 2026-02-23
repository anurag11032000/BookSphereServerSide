package com.anurag.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.anurag.entity.User;

@Repository
public interface UserRepo extends JpaRepository<User, String>{

}
