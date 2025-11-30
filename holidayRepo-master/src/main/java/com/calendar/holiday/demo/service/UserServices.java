package com.calendar.holiday.demo.service;

import com.calendar.holiday.demo.controller.HolidayController;
import com.calendar.holiday.demo.model.Reviews;
import com.calendar.holiday.demo.model.Users;
import com.calendar.holiday.demo.repository.UserRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServices {
    private static final Logger logger = LogManager.getLogger(HolidayController.class);
    @Autowired
    UserRepository userRepository;

    public String saveUserDetails(Users user){
        logger.info("Starting Inserting user service  details..");
        userRepository.save(user);
        logger.info("End Inserting user service  details..");
        return "User saved successfully";
    }
    public Optional<Users> updateUserDetails(Long userId, Users user) {
        logger.info("updating user details...");
        if (userRepository.existsById(userId)) {
            user.setUserId(userId);
            return Optional.of(userRepository.save(user));
        }
        return Optional.empty();
    }

    public Optional<Users> getUserById(Long userid) {
        return userRepository.findById(userid);
    }

    public void deleteUser(Long userId) {
        userRepository.deleteById(userId);
    }
}
