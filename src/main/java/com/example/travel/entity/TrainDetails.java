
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
@Table(name = "TRAIN_DETAILS")
public class TrainDetails {

    @Id
    private Long id;

    @OneToOne
    @JoinColumn(name = "form_id")
    private FormCommon formCommon;

    @Column(name = "project_b_code")
    private String projectBCode;

    @Column(name = "train_pnr")
    private String trainPnr;
}
