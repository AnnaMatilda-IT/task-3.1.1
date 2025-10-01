package com.annamatilda.springbootapp.dao;

import com.annamatilda.springbootapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Spring Data JPA автоматически создат реализацию CRUD-методов
}
