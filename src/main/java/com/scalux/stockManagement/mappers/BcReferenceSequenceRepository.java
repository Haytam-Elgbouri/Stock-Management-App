package com.scalux.stockManagement.mappers;

import com.scalux.stockManagement.entities.BcReferenceSequence;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface BcReferenceSequenceRepository
        extends JpaRepository<BcReferenceSequence, LocalDate> {
}