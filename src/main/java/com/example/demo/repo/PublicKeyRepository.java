package com.example.demo.repo;



import com.example.demo.model.PublicKey;
import com.example.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PublicKeyRepository extends JpaRepository<PublicKey, Long> {

    List<PublicKey> findByUserAndStatus(User user, com.example.demo.model.KeyStatus status);

    Optional<PublicKey> findByUserAndDeviceIdAndStatus(User user, String deviceId, com.example.demo.model.KeyStatus status);

    @Query("SELECT pk FROM PublicKey pk WHERE pk.user.id = :userId AND pk.status = 'ACTIVE'")
    List<PublicKey> findActiveKeysByUserId(@Param("userId") Long userId);

    @Query("SELECT pk FROM PublicKey pk WHERE pk.user.username = :username AND pk.status = 'ACTIVE'")
    List<PublicKey> findActiveKeysByUsername(@Param("username") String username);

    @Query("SELECT pk FROM PublicKey pk WHERE pk.user.militaryId = :militaryId AND pk.status = 'ACTIVE'")
    List<PublicKey> findActiveKeysByMilitaryId(@Param("militaryId") String militaryId);

    void deleteByUserAndDeviceId(User user, String deviceId);

    @Query("SELECT COUNT(pk) FROM PublicKey pk WHERE pk.user = :user AND pk.status = 'ACTIVE'")
    long countActiveKeysByUser(@Param("user") User user);
}
