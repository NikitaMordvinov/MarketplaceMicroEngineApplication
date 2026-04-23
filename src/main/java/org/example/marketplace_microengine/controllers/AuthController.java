package org.example.marketplace_microengine.controllers;

import lombok.RequiredArgsConstructor;
import org.example.marketplace_microengine.dto.AuthRequest;
import org.example.marketplace_microengine.dto.AuthResponse;
import org.example.marketplace_microengine.entities.User;
import org.example.marketplace_microengine.security.JwtUtil;
import org.example.marketplace_microengine.services.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public String register(@RequestBody User user){
      userService.register(user);
      return "User registered successfully";
    };

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request){
      User user = userService.findByUsername(request.getUsername());
      if (passwordEncoder.matches(request.getPassword(),user.getPassword())) {
          String token = jwtUtil.generateToken(user.getUsername());
          return  new AuthResponse(token);
      } else {
          throw new RuntimeException("Invalid password");
      }
    };
}
