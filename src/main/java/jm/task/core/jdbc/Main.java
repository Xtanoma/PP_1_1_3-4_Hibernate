package jm.task.core.jdbc;

import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;

public class Main {
    public static void main(String[] args) {
        // реализуйте алгоритм здесь
        UserService userService = new UserServiceImpl();

        // 1. Создание таблицы User(ов)
        userService.createUsersTable();

        // 2. Добавление 4 User(ов) в таблицу с данными на свой выбор.
        // После каждого добавления должен быть вывод в консоль (User с именем — name добавлен в базу данных)
        userService.saveUser("Чарльз", "Бэббидж", (byte)31);
        userService.saveUser("Ада", "Лавлейс", (byte)28);
        userService.saveUser("Джон", "фон Нейман", (byte)25);
        userService.saveUser("Алан", "Тьюринг", (byte)24);
        userService.saveUser("Клод", "Шеннон", (byte)21);

        // 3. Получение всех User из базы и вывод в консоль (должен быть переопределен toString в классе User)
        userService.getAllUsers();

        // 4. Очистка таблицы User(ов)
        userService.cleanUsersTable();

        // 5. Удаление таблицы
        userService.dropUsersTable();

    }
}
