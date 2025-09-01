package com.example.LoginAndRegistration.Repository;

import com.example.LoginAndRegistration.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Integer> {
  User findByEmail(String email);
}
