package com.wedneyalmeida.springboot.repository;

import com.wedneyalmeida.springboot.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query("SELECT u FROM User u WHERE u.username =:userName")
    User findByUsername(@Param("userName") String userName);
}
