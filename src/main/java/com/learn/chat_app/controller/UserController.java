package com.learn.chat_app.controller;

import com.learn.chat_app.dto.request.LoginRequestDTO;
import com.learn.chat_app.dto.request.RegisterRequestDTO;
import com.learn.chat_app.dto.response.LoginResponseDTO;
import com.learn.chat_app.dto.response.UserResponseDTO;
import com.learn.chat_app.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    @PostMapping("/register")
    public UserResponseDTO register(
            @Valid @RequestBody RegisterRequestDTO request
    ) {
        return service
                .register(request);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @RequestBody LoginRequestDTO request
    ) {
        return ResponseEntity.ok(service
                .login(request)
        );
    }
}
