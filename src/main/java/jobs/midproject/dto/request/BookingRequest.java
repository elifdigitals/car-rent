package jobs.midproject.dto.request;


import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jobs.midproject.dto.BookingCustomerInfoDto;

import java.time.LocalDate;

public record BookingRequest(
        @NotNull Long carId,
        @NotNull Long pickUpLocationId,
        @NotNull Long dropOffLocationId,
        @FutureOrPresent LocalDate startDate,
        @Future LocalDate endDate,
        @NotNull BookingCustomerInfoDto userInfo
) {
    public void validate() {
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("End date must be after start date");
        }
    }
}


