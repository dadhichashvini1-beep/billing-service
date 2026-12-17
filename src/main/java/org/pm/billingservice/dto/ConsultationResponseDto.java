package org.pm.billingservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ConsultationResponseDto {

    private Long id;

    private String consultationCode;

    private Long patientId;

    private Long doctorId;

    private Long appointmentId;


}
