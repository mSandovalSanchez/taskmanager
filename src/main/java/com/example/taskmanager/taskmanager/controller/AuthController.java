package com.example.taskmanager.taskmanager.controller;

import com.example.taskmanager.taskmanager.dto.AuthRequest;
import com.example.taskmanager.taskmanager.dto.AuthResponse;
import com.example.taskmanager.taskmanager.model.User;
import com.example.taskmanager.taskmanager.repository.UserRepository;
import com.example.taskmanager.taskmanager.segurity.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired 
    private AuthenticationManager authenticationManager;

    @Autowired 
    private JwtUtil jwtUtil;

    @Autowired 
    private UserRepository userRepository;

    @Autowired 
    private PasswordEncoder passwordEncoder;

    //LOGIN
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        //Autenticar las credenciales
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );
        //Buscar el usuario en la base de datos
        UserDetails userDetails = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        //Generar el token JWT
        String token = jwtUtil.generateToken(userDetails);
        //Devolver el token al cliente
        return ResponseEntity.ok(new AuthResponse(token));
    }
    //REGISTRO
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody AuthRequest request) {
        // Verificar si ya existe el usuario
        if (userRepository.existsByUsername(request.getUsername())) {
            return ResponseEntity.badRequest().body("USUARIO EXISTENTE");
        }
        // Crear un nuevo usuario
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);
        return ResponseEntity.ok("EL USUARIO SE REGISTRO CORRECTAMENTE");
    }
}
