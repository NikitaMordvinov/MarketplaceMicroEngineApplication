package org.example.marketplace_microengine.services;

import lombok.RequiredArgsConstructor;
import org.example.marketplace_microengine.entities.User;
import org.example.marketplace_microengine.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void register(User user){
        if(userRepository.existsByUsername(user.getUsername())){
            throw new RuntimeException("User already exist!");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if (user.getRole() == null) user.setRole("ROLE_USER");

        userRepository.save(user);
    };
    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

}
