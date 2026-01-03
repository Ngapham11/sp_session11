package com.ra.model.dto.requestDto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ProductRequestDto {
    @NotBlank(message = "name can not blank")
    @Size(min = 5,max = 100,message = "begin =5 , end=100")
    private String productName;
    @NotNull(message = "price can not null")
    @Min(50)
    private Double price;
    @NotNull(message = "stock can not null")
    private int stock;
    private MultipartFile image;
}
