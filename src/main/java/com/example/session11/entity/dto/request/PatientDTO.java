package com.example.session11.entity.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Setter;



@NoArgsConstructor
@AllArgsConstructor
@lombok.Getter
@Setter
@Builder
public class PatientDTO {
    @NotBlank(message = "Khong duoc de trong")
    private String fullName;
    private Integer age;
    @NotBlank
    @Pattern(regexp = "^(03|05|07|08|09)\\d{8}$",
            message = "Số điện thoại VN phải có 10 số, bắt đầu bằng 03,05,07,08,09")
    private String phoneNumber;

}
