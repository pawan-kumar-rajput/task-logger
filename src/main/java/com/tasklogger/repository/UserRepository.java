package com.tasklogger.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.tasklogger.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    @Query("select u from User u where u.username=:username")
    User findByUsername(@Param("username") String username);
}
