package com.scalux.stockManagement.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "bl_reference_sequence")
@Getter
@Setter
@NoArgsConstructor
public class BlReferenceSequence {

    @Id
    private LocalDate referenceDate;

    @Column(nullable = false)
    private Long lastNumber;
}