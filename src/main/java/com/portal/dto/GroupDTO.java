package com.portal.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GroupDTO {
    private Integer id;

    @NotBlank(message = "Tên nhóm không được để trống")
    private String name;

    private LocalDate createDate;
}
