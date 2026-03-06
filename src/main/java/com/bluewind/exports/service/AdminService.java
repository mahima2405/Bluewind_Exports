package com.bluewind.exports.service;

import com.bluewind.exports.config.AdminConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @Autowired
    private AdminConfig adminConfig;

    public boolean login(String username, String password) {
        return username.equals(adminConfig.getUsername())
                && password.equals(adminConfig.getPassword());
    }
}
