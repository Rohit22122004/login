package com.example.demo.model;



import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "public_keys")
@EntityListeners(AuditingEntityListener.class)
public class PublicKey {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @NotBlank
    @Column(columnDefinition = "TEXT")
    private String identityKey;

    @NotBlank
    @Column(columnDefinition = "TEXT")
    private String signedPreKey;

    @NotBlank
    @Column(columnDefinition = "TEXT")
    private String oneTimePreKey;

    @NotBlank
    @Column(length = 50)
    private String keyVersion;

    @Column(length = 100)
    private String deviceId;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private KeyStatus status = KeyStatus.ACTIVE;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;

    // Constructors
    public PublicKey() {}

    public PublicKey(User user, String identityKey, String signedPreKey, String oneTimePreKey, String keyVersion, String deviceId) {
        this.user = user;
        this.identityKey = identityKey;
        this.signedPreKey = signedPreKey;
        this.oneTimePreKey = oneTimePreKey;
        this.keyVersion = keyVersion;
        this.deviceId = deviceId;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getIdentityKey() { return identityKey; }
    public void setIdentityKey(String identityKey) { this.identityKey = identityKey; }

    public String getSignedPreKey() { return signedPreKey; }
    public void setSignedPreKey(String signedPreKey) { this.signedPreKey = signedPreKey; }

    public String getOneTimePreKey() { return oneTimePreKey; }
    public void setOneTimePreKey(String oneTimePreKey) { this.oneTimePreKey = oneTimePreKey; }

    public String getKeyVersion() { return keyVersion; }
    public void setKeyVersion(String keyVersion) { this.keyVersion = keyVersion; }

    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }

    public KeyStatus getStatus() { return status; }
    public void setStatus(KeyStatus status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
