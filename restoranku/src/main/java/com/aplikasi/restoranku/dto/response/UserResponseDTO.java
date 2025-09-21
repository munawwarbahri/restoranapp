package com.aplikasi.restoranku.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponseDTO {

    private Integer id;
    private String username;
    private String fullName;
    private String email;
    private String roleName;
}
