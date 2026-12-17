package org.pm.billingservice.repository;

import lombok.Value;
import org.pm.billingservice.model.Billing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BillingRepository extends JpaRepository<Billing, Long> {

    @Query(value = "select nextval('bill_code_seq')", nativeQuery = true)
    Long getNextBillSequence();

    Optional<Billing> findByConsultationId(Long consultationId);

    List<Billing> findByPatientId(Long patient);
}
