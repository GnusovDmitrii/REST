package ru.netology.rest.repository;

import org.springframework.stereotype.Repository;
import ru.netology.rest.model.Authorities;

import java.util.*;

@Repository
public class UserRepository {

    // В реальной системе данные брались бы из БД
    // Здесь используем тестовые данные для демонстрации
    private final Map<String, String> users = new HashMap<>();
    private final Map<String, List<Authorities>> authorities = new HashMap<>();

    public UserRepository() {
        // Добавляем тестовых пользователей
        users.put("admin", "password123");
        users.put("user", "qwerty");

        authorities.put("admin", Arrays.asList(Authorities.READ, Authorities.WRITE, Authorities.DELETE));
        authorities.put("user", Arrays.asList(Authorities.READ));
    }

    public List<Authorities> getUserAuthorities(String user, String password) {
        // Проверяем существование пользователя и совпадение пароля
        if (users.containsKey(user) && users.get(user).equals(password)) {
            return authorities.get(user);
        }
        return Collections.emptyList(); // Возвращаем пустой список при ошибке
    }
}
