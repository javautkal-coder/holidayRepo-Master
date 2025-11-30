package com.calendar.holiday.demo.repository;

import com.calendar.holiday.demo.model.CancellationRefund;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CancellationRefundRepository extends JpaRepository<CancellationRefund,Long> {
}
