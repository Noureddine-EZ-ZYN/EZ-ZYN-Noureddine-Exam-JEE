package net.noureddine.examenjee.repository;

import net.noureddine.examenjee.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}