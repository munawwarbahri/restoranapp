package com.aplikasi.restoranku.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequestDTO {

    private String username;
    private String fullName;
    private String password;
    private String email;
    private String phone;
    private Integer roleId;
}
