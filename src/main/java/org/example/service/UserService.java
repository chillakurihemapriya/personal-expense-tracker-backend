package org.example.service;

import org.example.model.AppUser;

public interface UserService {
    AppUser saveUser(AppUser user);
    AppUser findByUserName(String userName);
}
