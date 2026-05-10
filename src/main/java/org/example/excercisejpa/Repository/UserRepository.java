package org.example.excercisejpa.Repository;

import org.example.excercisejpa.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
