package org.pm.billingservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BillingRequestDto {

    @NotNull(message = "Consultation id must be required")
    private Long consultationId;

    @NotNull(message = "consultation fee can not be empty")
    private Double consultationFee;

    @NotNull(message = "Medicine fee is required")
    private Double medicineFee;

    @NotNull(message = "lab fee field can not be empty")
    private Double labFee;



}
