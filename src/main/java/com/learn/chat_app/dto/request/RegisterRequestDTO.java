package com.learn.chat_app.dto.request;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class RegisterRequestDTO {

    private String name;

    private String email;

    private String password;
}