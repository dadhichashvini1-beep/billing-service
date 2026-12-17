package org.pm.billingservice.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class BillingResponseDto {

    private Long id;

    private String billCode;

    private Long patientId;

    private Long consultationId;

    private Double consultationFee;

    private Double medicineFee;

    private Double labFee;

    private Double totalAmount;

    private String paymentStatus;

    private LocalDateTime billDate;
}
