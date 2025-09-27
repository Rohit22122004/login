package com.example.demo.service;




import com.example.demo.dto.AuthResponse;
import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.PublicKeyResponse;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.model.PublicKey;
import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.model.UserStatus;
import com.example.demo.repo.PublicKeyRepository;
import com.example.demo.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PublicKeyRepository publicKeyRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findActiveUserByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .authorities(user.getRoles().stream()
                        .map(role -> "ROLE_" + role.name())
                        .toArray(String[]::new))
                .build();
    }

    public AuthResponse register(RegisterRequest request) {
        // Validate unique constraints
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username is already taken!");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email is already in use!");
        }

        if (userRepository.existsByMilitaryId(request.getMilitaryId())) {
            throw new RuntimeException("Military ID is already registered!");
        }

        // Create user
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setMilitaryId(request.getMilitaryId());
        user.setRank(request.getRank());
        user.setUnit(request.getUnit());
        user.setStatus(UserStatus.ACTIVE);

        // Set default role
        Set<Role> roles = new HashSet<>();
        roles.add(Role.SOLDIER);
        user.setRoles(roles);

        user = userRepository.save(user);

        // Store public keys
        PublicKey publicKey = new PublicKey();
        publicKey.setUser(user);
        publicKey.setIdentityKey(request.getIdentityKey());
        publicKey.setSignedPreKey(request.getSignedPreKey());
        publicKey.setOneTimePreKey(request.getOneTimePreKey());
        publicKey.setKeyVersion(request.getKeyVersion());
        publicKey.setDeviceId(request.getDeviceId());

        publicKeyRepository.save(publicKey);

        // Generate tokens
        UserDetails userDetails = loadUserByUsername(user.getUsername());
        String accessToken = jwtService.generateToken(userDetails);
        String refreshToken = jwtService.generateRefreshToken(userDetails);

        return new AuthResponse(
                accessToken,
                refreshToken,
                jwtService.getExpirationTime(),
                user.getUsername(),
                user.getEmail(),
                user.getMilitaryId(),
                user.getRank(),
                user.getUnit(),
                user.getRoles().stream().map(Enum::name).collect(Collectors.toSet())
        );
    }

    public AuthResponse login(LoginRequest request) {
        UserDetails userDetails = loadUserByUsername(request.getUsername());

        if (!passwordEncoder.matches(request.getPassword(), userDetails.getPassword())) {
            throw new RuntimeException("Invalid password!");
        }

        String accessToken = jwtService.generateToken(userDetails);
        String refreshToken = jwtService.generateRefreshToken(userDetails);

        User user = userRepository.findByUsername(request.getUsername()).orElseThrow();

        return new AuthResponse(
                accessToken,
                refreshToken,
                jwtService.getExpirationTime(),
                user.getUsername(),
                user.getEmail(),
                user.getMilitaryId(),
                user.getRank(),
                user.getUnit(),
                user.getRoles().stream().map(Enum::name).collect(Collectors.toSet())
        );
    }

    public List<PublicKeyResponse> getPublicKeys(String userId) {
        User user = userRepository.findById(Long.parseLong(userId))
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<PublicKey> keys = publicKeyRepository.findActiveKeysByUserId(user.getId());

        return keys.stream()
                .map(key -> new PublicKeyResponse(
                        key.getUser().getId().toString(),
                        key.getIdentityKey(),
                        key.getSignedPreKey(),
                        key.getOneTimePreKey(),
                        key.getKeyVersion(),
                        key.getDeviceId(),
                        key.getStatus().name()
                ))
                .collect(Collectors.toList());
    }

    public PublicKeyResponse getPublicKeyByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<PublicKey> keys = publicKeyRepository.findActiveKeysByUsername(username);
        if (keys.isEmpty()) {
            throw new RuntimeException("No active keys found for user");
        }

        // Return the most recent key
        PublicKey key = keys.get(0);
        return new PublicKeyResponse(
                key.getUser().getId().toString(),
                key.getIdentityKey(),
                key.getSignedPreKey(),
                key.getOneTimePreKey(),
                key.getKeyVersion(),
                key.getDeviceId(),
                key.getStatus().name()
        );
    }
}
