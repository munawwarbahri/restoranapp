package com.aplikasi.restoranku.controller;

import com.aplikasi.restoranku.dto.request.LoginRequestDTO;
import com.aplikasi.restoranku.dto.response.ApiResponseDTO;
import com.aplikasi.restoranku.dto.response.LoginResponseDTO;
import com.aplikasi.restoranku.dto.response.UserResponseDTO;
import com.aplikasi.restoranku.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponseDTO<LoginResponseDTO>> login(@RequestBody LoginRequestDTO dto) {
        LoginResponseDTO response = userService.login(dto);
        return ResponseEntity.ok(ApiResponseDTO.<LoginResponseDTO>builder()
                .success(true)
                .message("Login berhasil")
                .data(response)
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<UserResponseDTO>> getUserById(@PathVariable Integer id) {
        UserResponseDTO responseDTO = userService.getUserById(id);
        return ResponseEntity.ok(ApiResponseDTO.<UserResponseDTO>builder()
                .success(true)
                .message("Data User ditemukan")
                .data(responseDTO)
                .build());
    }
}
