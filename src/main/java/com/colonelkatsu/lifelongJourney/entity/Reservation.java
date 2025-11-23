package com.colonelkatsu.lifelongJourney.entity;

import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor

public class Reservation {
    @Id
    @GeneratedValue(generator = "sequence-generator")
    @GenericGenerator(name = "sequence-generator", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator", parameters = {
        @Parameter(name = "sequence_name", value = "reservation_sequence"),
        @Parameter(name = "initial_value", value = "0"),
        @Parameter(name = "increment_size", value = "1")
    })
    private Long id;

    @NotBlank
    private String fullname;

    @NotBlank
    private String message;

    @NotNull
    private Boolean attendance;

    private Integer attendee;

    private LocalDateTime createdAt;   
}