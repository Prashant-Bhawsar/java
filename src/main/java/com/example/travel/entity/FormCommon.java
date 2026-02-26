
package com.example.travel.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
@Table(name = "FORM_COMMON")
public class FormCommon {

    @Id
    private Long id;

    private String type;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "submission_date")
    private LocalDate submissionDate;


    @OneToOne(mappedBy = "formCommon")
    private FlightDetails flightDetails;

    @OneToOne(mappedBy = "formCommon")
    private TrainDetails trainDetails;
}
