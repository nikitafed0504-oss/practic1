package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
@RestController
@RequestMapping("/api")
public class DemoApplication {

    private Map<Integer, String> users = new HashMap<>();

    public DemoApplication() {
        // Инициализируем тестовых пользователей
        users.put(1, "John Doe");
        users.put(2, "Jane Smith");
        users.put(3, "Bob Johnson");
    }

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    // Простые GET endpoints
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, Spring Boot!";
    }

    @GetMapping("/hello/{name}")
    public String sayHelloToName(@PathVariable String name) {
        return "Hello, " + name + "!";
    }

    @GetMapping("/greet")
    public String greetWithParam(@RequestParam(defaultValue = "World") String name) {
        return "Hello, " + name + "!";
    }

    // User endpoints
    @GetMapping("/users")
    public Map<Integer, String> getAllUsers() {
        return users;
    }

    @GetMapping("/users/{id}")
    public String getUserById(@PathVariable int id) {
        return users.getOrDefault(id, "User not found");
    }

    @PostMapping("/users")
    public String createUser(@RequestBody String userName) {
        int newId = users.size() + 1;
        users.put(newId, userName);
        return "User created with ID: " + newId;
    }

    @PutMapping("/users/{id}")
    public String updateUser(@PathVariable int id, @RequestBody String userName) {
        if (users.containsKey(id)) {
            users.put(id, userName);
            return "User updated successfully";
        }
        return "User not found";
    }

    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable int id) {
        if (users.containsKey(id)) {
            users.remove(id);
            return "User deleted successfully";
        }
        return "User not found";
    }

    // Дополнительные примеры endpoints
    @GetMapping("/info")
    public String getAppInfo() {
        return "Spring Boot Demo Application v1.0";
    }

    @GetMapping("/status")
    public Map<String, String> getStatus() {
        Map<String, String> status = new HashMap<>();
        status.put("status", "OK");
        status.put("timestamp", String.valueOf(System.currentTimeMillis()));
        status.put("users_count", String.valueOf(users.size()));
        return status;
    }
}