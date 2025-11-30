package com.calendar.holiday.demo.repository;

import com.calendar.holiday.demo.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<Users, Long> {
    Users findByUsername(String username);
    String findRoleByUsername(String username);


}
