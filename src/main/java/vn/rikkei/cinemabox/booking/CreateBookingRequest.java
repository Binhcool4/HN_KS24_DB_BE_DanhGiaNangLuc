package vn.rikkei.cinemabox.booking;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CreateBookingRequest(
        @NotNull(message = "Không được để trống") Long customerId,
        @NotNull(message = "Không được để trống") Long showtimeId,
        @NotNull(message = "Không được để trống") @Min(value = 1, message = "quantity từ 1 đến 5")
        @Max(value = 5, message = "quantity từ 1 đến 5") Integer quantity) {
}