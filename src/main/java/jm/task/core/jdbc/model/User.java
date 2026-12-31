package jm.task.core.jdbc.model;

import jakarta.persistence.*;

// Это старые импорты для хибера старше версии 7.0.0
//import javax.persistence.Column;
//import javax.persistence.Entity;
//import javax.persistence.Id;
//import javax.persistence.Table;

@Entity
@Table(name = "users") // Задаём название таблицы для сущностей
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 128)
    private String name;

    @Column //FIXME - дописать
    private String lastName;

    @Column //FIXME - дописать
    private Byte age;

    public User() {
    }

    public User(String name, String lastName, Byte age) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name не может быть null или пустым!");
        }
        if (lastName == null || lastName.isBlank()){
            throw new IllegalArgumentException("lastName не может быть null или пустым!");
        }
        if (age < 0) {
            throw new IllegalArgumentException("age не может быть отрицательным");
        }
        this.name = name;
        this.lastName = lastName;
        this.age = age;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        if (id < 0) {
            throw new IllegalArgumentException("id не может быть отрицательным");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name не может быть null или пустым!");
        }
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.isBlank()){
            throw new IllegalArgumentException("lastName не может быть null или пустым!");
        }
        this.lastName = lastName;
    }

    public Byte getAge() {
        return age;
    }

    public void setAge(Byte age) {
        this.age = age;
    }
}
