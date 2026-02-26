
package com.example.travel.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "FLIGHT_DETAILS")
public class FlightDetails {

    @Id
    private Long id;

    @OneToOne
    @JoinColumn(name = "form_id")
    private FormCommon formCommon;

    @Column(name = "project_a_code")
    private String projectACode;

    @Column(name = "flight_number")
    private String flightNumber;
}
