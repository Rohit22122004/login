package com.example.demo.repo;



import com.example.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    Optional<User> findByEmail(String email);

    Optional<User> findByMilitaryId(String militaryId);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    boolean existsByMilitaryId(String militaryId);

    @Query("SELECT u FROM User u WHERE u.username = :username AND u.status = 'ACTIVE'")
    Optional<User> findActiveUserByUsername(@Param("username") String username);

    @Query("SELECT u FROM User u WHERE u.militaryId = :militaryId AND u.status = 'ACTIVE'")
    Optional<User> findActiveUserByMilitaryId(@Param("militaryId") String militaryId);
}

