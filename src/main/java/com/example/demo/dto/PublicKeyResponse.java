package com.example.demo.dto;



public class PublicKeyResponse {

    private String userId;
    private String identityKey;
    private String signedPreKey;
    private String oneTimePreKey;
    private String keyVersion;
    private String deviceId;
    private String status;

    // Constructors
    public PublicKeyResponse() {}

    public PublicKeyResponse(String userId, String identityKey, String signedPreKey, String oneTimePreKey,
                             String keyVersion, String deviceId, String status) {
        this.userId = userId;
        this.identityKey = identityKey;
        this.signedPreKey = signedPreKey;
        this.oneTimePreKey = oneTimePreKey;
        this.keyVersion = keyVersion;
        this.deviceId = deviceId;
        this.status = status;
    }

    // Getters and Setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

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

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

