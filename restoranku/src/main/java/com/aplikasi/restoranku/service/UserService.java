package com.aplikasi.restoranku.service;

import com.aplikasi.restoranku.dto.request.LoginRequestDTO;
import com.aplikasi.restoranku.dto.request.UserRequestDTO;
import com.aplikasi.restoranku.dto.response.LoginResponseDTO;
import com.aplikasi.restoranku.dto.response.UserResponseDTO;
import com.aplikasi.restoranku.model.Role;
import com.aplikasi.restoranku.model.User;
import com.aplikasi.restoranku.repository.UserRepository;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;




@Service
@RequiredArgsConstructor
@Getter
@Setter
@Builder
public class UserService {

    private final UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserResponseDTO createUser(UserRequestDTO dto, Role role) {
        User user = User.builder()
                .username(dto.getFullName().toLowerCase().replace(" ", ""))
                .password(passwordEncoder.encode("password"))
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .role(role)
                .build();
        User savedUser = userRepository.save(user);

        return UserResponseDTO.builder()
                .id(savedUser.getId())
                .username(savedUser.getUsername())
                .fullName(savedUser.getFullName())
                .email(savedUser.getEmail())
                .roleName(savedUser.getRole().name())
                .build();
    }

    public LoginResponseDTO login(LoginRequestDTO dto) {
        User user = userRepository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new RuntimeException("Username tidak ditemukan"));

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Password salah");
        }

        return LoginResponseDTO.builder()
                .userId(user.getId())
                .fullName(user.getFullName())
                .roleName(user.getRole().name())
                .message("Login berhasil")
                .build();
    }

    public UserResponseDTO getUserById(Integer id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User tidak ditemukan"));

        return UserResponseDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .roleName(user.getRole().name())
                .build();
    }
}
