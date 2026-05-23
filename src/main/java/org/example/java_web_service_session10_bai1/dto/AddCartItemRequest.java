package org.example.java_web_service_session10_bai1.dto;


import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddCartItemRequest {

    @NotBlank(message = "User Id không được để trống")
    private String userId;

    @NotBlank(message = "Id sản phẩm không được để trống")
    private String productId;

    @NotNull(message = "Số lượng không được để trống")
    @Min(value = 1, message = "Số lượng phải > 0")
    private Integer quantity;
}
