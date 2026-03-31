package com.portal.dto;

import lombok.*;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountResponseDTO {
    private Integer id;
    private String username;
    private String fullName;
    private String email;
    private Set<String> groupNames; // Chú trọng vào tên các nhóm mà User đang tham gia
}
