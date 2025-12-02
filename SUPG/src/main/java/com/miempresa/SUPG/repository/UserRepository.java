package com.miempresa.SUPG.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.miempresa.SUPG.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    
}
