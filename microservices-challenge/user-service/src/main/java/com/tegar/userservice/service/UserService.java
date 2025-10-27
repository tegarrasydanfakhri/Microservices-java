package com.tegar.userservice.service;

import com.tegar.userservice.model.User;
import com.tegar.userservice.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository repo;
    public UserService(UserRepository repo) { this.repo = repo; }
    public Page<User> list(int pageNum, int pageSize) {
        return repo.findAll(PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createdAt")));
    }
    public Optional<User> find(Long id) { return repo.findById(id); }
    public User create(String name) {
        User u = new User(name);
        return repo.save(u);
    }
}
