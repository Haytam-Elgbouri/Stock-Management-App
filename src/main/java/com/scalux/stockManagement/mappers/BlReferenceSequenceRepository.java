package com.scalux.stockManagement.mappers;

import com.scalux.stockManagement.entities.BcReferenceSequence;
import com.scalux.stockManagement.entities.BlReferenceSequence;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface BlReferenceSequenceRepository
        extends JpaRepository<BlReferenceSequence, LocalDate> {
}