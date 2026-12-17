package org.pm.billingservice.exception;

import jakarta.validation.constraints.NotNull;

public class ConsultationNotFoundException extends RuntimeException{

    public ConsultationNotFoundException(String msg, @NotNull(message = "Consultation id must be required") Long consultationId){
        super(msg);
    }

    public ConsultationNotFoundException(String msg){
        super(msg);
    }
}
