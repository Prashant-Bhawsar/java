
package com.example.travel.repository;

import com.example.travel.entity.FormCommon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface FormCommonRepository extends JpaRepository<FormCommon, Long> {
    Page<FormCommon> findByTypeOrderBySubmissionDateDesc(String type, Pageable pageable);
    Page<FormCommon> findAllByOrderBySubmissionDateDesc(Pageable pageable);
}
