package com.example.demo.dto;



import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterRequest {

    @NotBlank
    @Size(min = 3, max = 50)
    private String username;

    @NotBlank
    @Size(max = 100)
    @Email
    private String email;

    @NotBlank
    @Size(min = 8, max = 120)
    private String password;

    @NotBlank
    @Size(max = 50)
    private String militaryId;

    @NotBlank
    @Size(max = 100)
    private String rank;

    @NotBlank
    @Size(max = 100)
    private String unit;

    @NotBlank
    private String identityKey;

    @NotBlank
    private String signedPreKey;

    @NotBlank
    private String oneTimePreKey;

    @NotBlank
    @Size(max = 50)
    private String keyVersion;

    private String deviceId;

    // Constructors
    public RegisterRequest() {}

    // Getters and Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getMilitaryId() { return militaryId; }
    public void setMilitaryId(String militaryId) { this.militaryId = militaryId; }

    public String getRank() { return rank; }
    public void setRank(String rank) { this.rank = rank; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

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
}
