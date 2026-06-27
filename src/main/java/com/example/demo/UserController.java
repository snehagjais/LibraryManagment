package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

/**
 * REST Controller exposing two endpoints:
 * <p>
 * GET  /api/users        → returns all users
 * POST /api/users        → creates a new user
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    // Constructor injection (recommended over @Autowired on field)

    // ---------------------------------------------------------------
    // Endpoint 1: GET /api/users
    // Returns the full list of users with HTTP 200 OK
    // ---------------------------------------------------------------
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }
    // ✅ GET User by ID from URL path
    // URL: GET http://localhost:8080/api/Users/3

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {

        User user = userService.getUserById(id);

        if (user == null) {
            System.out.println("{\"message\": \"User not found with id: " + id + "\"}");
        }

        return ResponseEntity.ok(user);
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<User> getUserByName(@PathVariable String name) {

        User user = userService.getUserByName(name);

        if (user == null) {
            System.out.println("{\"message\": \"User not found with name: " + name + "\"}");
        }

        return ResponseEntity.ok(user);
    }

    // ✅ POST - Add User
    @PostMapping("/add")
    public ResponseEntity<?> createUser(@RequestBody User user) {
        int newId = userService.createUser(user);
        return ResponseEntity.ok("User saved with ID: " + newId);
    }


    // ✅ PUT - Update User
    @PutMapping("/update/{id}")

    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody User user) {
        boolean updated = userService.update(id, user);
        if (!updated)
            return ResponseEntity.status(404).body("User not found with id: " + id);
        return ResponseEntity.ok("User updated successfully!");
    }

    // ✅ DELETE - Delete User
    @DeleteMapping("/delete/{idStr}")
    public ResponseEntity<?> deleteUser(@PathVariable String idStr) {
        String[] ids=idStr.split(",");
        for(String str:ids) {
            int id = Integer.parseInt(str);
            boolean deleted = userService.deleteById(id);
            if (!deleted)
                return ResponseEntity.status(404).body("User not found with id: " + id);
        }
        return ResponseEntity.ok("User deleted successfully!");
    }

}
