package com.example.password.controller;

import com.example.password.controller.dto.RegisterUserRequest;
import com.example.password.controller.dto.UserResponse;
import com.example.password.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterUserRequest request,
                                                 UriComponentsBuilder uriBuilder) {
        UserResponse response = UserResponse.from(userService.register(request));

        return ResponseEntity
                .created(uriBuilder.path("/api/v1/users/{id}").build(response.id()))
                .body(response);
    }
}
