package com.example.demo;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class DatingAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(DatingAppApplication.class, args);
	}

	@Bean
	public CommandLineRunner initData(UserRepository repository) {
		return args -> {
			// Создаем анкету
			User alex = new User();
			alex.setName("Алексей");
			alex.setAge(24);
			alex.setBio("Ищу единомышленников для изучения Java и прогулок по городу.");
			alex.setInterests(List.of("Программирование", "Кино", "Спорт"));

			// Сохраняем в базу
			repository.save(alex);

			System.out.println("--- Тестовый пользователь успешно добавлен в базу! ---");
		};
	}
}