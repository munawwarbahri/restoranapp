package com.aplikasi.restoranku.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponseDTO {

    private Integer userId;
    private String fullName;
    private String roleName;
    private String image;
    private String message;
}
