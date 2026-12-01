package org.devforce.userapi.services.impl;

import lombok.RequiredArgsConstructor;
import org.devforce.userapi.domain.User;
import org.devforce.userapi.repositories.UserRepository;
import org.devforce.userapi.services.UserService;
import org.devforce.userapi.services.exceptions.ObjectNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository repository;

    @Override
    public User findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new ObjectNotFoundException("Object not found"));
    }

    @Override
    public List<User> findAll() {
        return repository.findAll();
    }
}
