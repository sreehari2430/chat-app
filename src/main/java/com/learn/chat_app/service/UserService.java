package com.learn.chat_app.service;

import com.learn.chat_app.dto.request.LoginRequestDTO;
import com.learn.chat_app.dto.request.RegisterRequestDTO;
import com.learn.chat_app.dto.response.LoginResponseDTO;
import com.learn.chat_app.dto.response.UserResponseDTO;
import com.learn.chat_app.exception.InvalidCredentialException;
import com.learn.chat_app.exception.UserAlreadyExistsException;
import com.learn.chat_app.model.User;
import com.learn.chat_app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final JwtService jwtService;

    private final UserRepository repository;

    private final PasswordEncoder encoder;

    public UserResponseDTO register(
            RegisterRequestDTO request
    ) {
        Optional.of(request.getEmail())
                .filter(repository::existsByEmail)
                .ifPresent(email -> {
                            throw new UserAlreadyExistsException(
                                    "Email already exists"
                            );
                        });

        String encryptedPassword = encoder
                .encode(request.getPassword());

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(encryptedPassword)
                .build();

        User savedUser = repository.save(user);

        return UserResponseDTO.builder()
                .name(savedUser.getName())
                .email(savedUser.getEmail())
                .build();
    }

    public LoginResponseDTO login(
            LoginRequestDTO request
    ) {
        User user = repository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new InvalidCredentialException(
                                "Invalid email or password"
                        )
                );

        boolean matches = encoder.matches(
                request.getPassword(),
                user.getPassword()
        );

        if (!matches) {
            throw new InvalidCredentialException(
                    "Invalid email or password"
            );
        }

        String token = jwtService
                .generateToken(user.getEmail());

        return  LoginResponseDTO.builder()
                .token(token)
                .build();
    }
}
