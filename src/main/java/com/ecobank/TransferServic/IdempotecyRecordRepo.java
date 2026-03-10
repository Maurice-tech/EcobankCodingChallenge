package com.ecobank.TransferServic;

import org.hibernate.boot.models.JpaAnnotations;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IdempotecyRecordRepo extends JpaRepository<IdempotecyRecord, Long> {
}
