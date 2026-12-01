package org.devforce.userapi.services;

import org.devforce.userapi.domain.User;

import java.util.List;

public interface UserService {
    User findById(Long id);
    List<User> findAll();
}
