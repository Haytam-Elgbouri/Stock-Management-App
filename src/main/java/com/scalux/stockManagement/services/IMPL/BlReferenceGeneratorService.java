package com.scalux.stockManagement.services.IMPL;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
public class BlReferenceGeneratorService {

    private final JdbcTemplate jdbcTemplate;

    private static final ZoneId ZONE =
            ZoneId.of("Africa/Casablanca");

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("ddMMyyyy");

    public String generateReference(String bccReference) {

        LocalDate today = LocalDate.now(ZONE);

        Long sequence = jdbcTemplate.queryForObject(
                """
                INSERT INTO bl_reference_sequence
                    (reference_date, last_number)
                VALUES (?, 1)
                ON CONFLICT (reference_date)
                DO UPDATE SET
                    last_number = bl_reference_sequence.last_number + 1
                RETURNING last_number
                """,
                Long.class,
                Date.valueOf(today)
        );

        return bccReference + "_" + today.format(DATE_FORMAT)
                + "_" + String.format("%02d", sequence);
    }

    public String previewReference(String bccReference) {
        LocalDate today = LocalDate.now(ZONE);

        Long sequence = jdbcTemplate.queryForObject(
                """
                SELECT COALESCE(
                    (SELECT last_number + 1
                     FROM bl_reference_sequence
                     WHERE reference_date = ?),
                    1
                )
                """,
                Long.class,
                Date.valueOf(today)
        );

        return bccReference + "_" + today.format(DATE_FORMAT)
                + "_" + String.format("%02d", sequence);
    }
}