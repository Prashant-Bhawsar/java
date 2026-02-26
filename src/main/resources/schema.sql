
CREATE TABLE FORM_COMMON (
    id BIGINT PRIMARY KEY,
    type VARCHAR(10),
    created_by VARCHAR(50),
    submission_date DATE
);

CREATE TABLE FLIGHT_DETAILS (
    id BIGINT PRIMARY KEY,
    form_id BIGINT,
    project_a_code VARCHAR(20),
    flight_number VARCHAR(20),
    CONSTRAINT fk_flight_form FOREIGN KEY (form_id) REFERENCES FORM_COMMON(id)
);

CREATE TABLE TRAIN_DETAILS (
    id BIGINT PRIMARY KEY,
    form_id BIGINT,
    project_b_code VARCHAR(20),
    train_pnr VARCHAR(20),
    CONSTRAINT fk_train_form FOREIGN KEY (form_id) REFERENCES FORM_COMMON(id)
);
