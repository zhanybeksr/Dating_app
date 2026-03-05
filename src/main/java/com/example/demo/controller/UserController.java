package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Говорит Спрингу, что это точка входа для веб-запросов
@RequestMapping("/api/users") // Все запросы будут начинаться с этого адреса
public class UserController {

    @Autowired // Автоматически подключает наш пульт управления базой (репозиторий)
    private UserRepository userRepository;

    // Получить список всех людей для знакомства
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Добавить нового пользователя (регистрация анкеты)
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userRepository.save(user);
    }

    // Поиск по интересам: http://localhost:8080/api/users/search?interest=Кино
    @GetMapping("/search")
    public List<User> searchByInterest(@RequestParam String interest) {
        return userRepository.findByInterestsContaining(interest);
    }
}