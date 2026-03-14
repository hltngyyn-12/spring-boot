package com.ou.helloworld.lab3.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.time.LocalDateTime;

import org.springframework.stereotype.Repository;

import com.ou.helloworld.lab3.model.User;

import jakarta.annotation.PostConstruct;

@Repository
public class UserRepository {

    private final Map<Long, User> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<User> findAll() {
        return new ArrayList<>(store.values());
    }

    @PostConstruct
    public void init() {
        User user1 = new User(null, "john_doe", "John Doe", "john.doe@example.com", LocalDateTime.now());
        User user2 = new User(null, "jane_smith", "Jane Smith", "jane.smith@example.com", LocalDateTime.now());
        save(user1);
        save(user2);
    }

    public User findById(Long id) {
        return store.get(id);
    }

    public User save(User user) {
        if (user.getId() == null) {
            user.setId(idGenerator.getAndIncrement());
        }
        store.put(user.getId(), user);
        return user;
    }
}