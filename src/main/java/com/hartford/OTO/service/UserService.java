package com.hartford.OTO.service;

import com.hartford.OTO.entity.User;
import com.hartford.OTO.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;
    public User createUser(User user) {
        user.setId(null);
        if (user.getProfile() != null) {
            user.getProfile().setId(null);
        }
        return userRepo.save(user);
    }

}
