package com.example.demo;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;


@Service
//@RequiredArgsConstructor

public class UserService {

    private final UserRepository userRepository;

//   x

    private final List<User> users = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    // Pre-populate with sample data
    // public UserService() {
    //     users.add(new User(idCounter.getAndIncrement(), "Alice Johnson", "alice@example.com"));
    //     users.add(new User(idCounter.getAndIncrement(), "Bob Smith",    "bob@example.com"));
    //     users.add(new User(idCounter.getAndIncrement(), "Carol White",  "carol@example.com"));
    // }

    private final UserDAO userDao;

    public UserService(UserRepository userRepository, UserDAO userDAO) {
        this.userRepository = userRepository;
        this.userDao = userDAO;
    }

    /**
     * Returns all users.
     */
    public List<User> getAllUsers() {
        List<User> users = userDao.getAllUsers();
        return new ArrayList<>(users);
    }

    public User getUserById(Long id) {
    //    return userRepository.findById(id).orElse(null);
        return userDao.getUserById(id);
    }

    public User getUserByName(String name) {
        return userDao.getUserByName(name);
    }
    // POST
    public int createUser(User user) {
        return userDao.createUser(user);
    }

    // UPDATE
    public boolean update(int id, User user) {
        return userDao.update(id, user);
    }

    // DELETE
    public boolean deleteById(int id) {
        return userDao.deleteById(id);
    }
}

