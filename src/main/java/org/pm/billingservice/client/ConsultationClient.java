package org.pm.billingservice.client;

import org.pm.billingservice.dto.ConsultationResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "consultation-service", url = "http://localhost:8084")
public interface ConsultationClient {

    @GetMapping("/cunsultations/{id}")
    ConsultationResponseDto getConsultation(@PathVariable Long id);
}
