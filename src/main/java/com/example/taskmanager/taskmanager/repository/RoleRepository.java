package com.example.taskmanager.taskmanager.repository;

import com.example.taskmanager.taskmanager.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);
}
