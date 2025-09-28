package com.ozcan.rental.service;

import com.ozcan.rental.dao.UserDAO;
import com.ozcan.rental.model.User;
import com.ozcan.rental.util.HashUtil;

public class AuthService {
    private UserDAO userDAO;

    public AuthService(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    // Kullanıcı giriş
    public User login(String email, String password) {
        String hashed = HashUtil.sha256(password);
        for (User u : userDAO.getAllUsers()) {
            if(u.getEmail().equals(email) && u.getPasswordHash().equals(hashed)) {
                return u;
            }
        }
        return null; // login başarısız
    }

    // Yeni kullanıcı ekle
    public void register(String name, String email, String password, String role, boolean isCorporate) {
        String hashed = HashUtil.sha256(password);
        User u = new User(0, name, email, hashed, role, isCorporate, null);
        userDAO.addUser(u);
        System.out.println("Kullanıcı başarıyla kaydedildi: " + name);
    }
}
