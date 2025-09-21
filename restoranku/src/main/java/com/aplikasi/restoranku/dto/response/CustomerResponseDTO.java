package com.aplikasi.restoranku.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerResponseDTO {

    private Integer id;
    private String fullName;
    private String phone;
}
