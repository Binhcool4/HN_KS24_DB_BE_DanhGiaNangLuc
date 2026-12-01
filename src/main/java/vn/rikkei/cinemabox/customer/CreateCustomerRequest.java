package vn.rikkei.cinemabox.customer;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateCustomerRequest(
        @NotBlank(message = "Không được để trống") @Size(max = 100, message = "Tối đa 100 ký tự")
        String fullName,
        @NotBlank(message = "Không được để trống") @Email(message = "Email không hợp lệ") @Size(max = 150, message = "Tối đa 150 ký tự")
        String email,
        @Pattern(regexp = "(^$|^0[35789][0-9]{8}$)", message = "Số điện thoại không hợp lệ")
        String phone,
        @Pattern(regexp = "(^$|STANDARD|GOLD)", message = "memberLevel chỉ nhận STANDARD hoặc GOLD")
        String memberLevel) {
}