package com.calendar.holiday.demo.service;
import com.calendar.holiday.demo.model.CancellationRefund;
import com.calendar.holiday.demo.model.Payment;
import com.calendar.holiday.demo.repository.CancellationRefundRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CancellationRefundService {

    @Autowired
    private CancellationRefundRepository cancellationRefundRepository;

    public List<CancellationRefund> getAllCancellationRefunds() {
        return cancellationRefundRepository.findAll();
    }

    public Optional<CancellationRefund> getCancellationRefundById(Long id) {
        return cancellationRefundRepository.findById(id);
    }

    public CancellationRefund createCancellationRefund(CancellationRefund cancellationRefund) {
        return (CancellationRefund) cancellationRefundRepository.save(cancellationRefund);
    }

   /* public CancellationRefund updateCancellationRefund(Long id, CancellationRefund updatedCancellationRefund) {
        return cancellationRefundRepository.findById(id).map(cancellationRefund -> {
            CancellationRefund  canRefund = (CancellationRefund) cancellationRefund;
            canRefund.setBooking(updatedCancellationRefund.getBooking());
            canRefund.setCancellationDate(updatedCancellationRefund.getCancellationDate());
            canRefund.setRefundAmount(updatedCancellationRefund.getRefundAmount());
            return cancellationRefundRepository.save(cancellationRefund);
        }).orElseThrow(() -> new RuntimeException("CancellationRefund not found with id " + id));
    }*/
   /*public CancellationRefund updateCancellationRefund(Long id, CancellationRefund updatedCancellationRefund) {
       return cancellationRefundRepository.findById(id).map(cancellationRefund -> {
           cancellationRefund.setBooking(updatedCancellationRefund.getBooking());
           cancellationRefund.setCancellationDate(updatedCancellationRefund.getCancellationDate());
           cancellationRefund.setRefundAmount(updatedCancellationRefund.getRefundAmount());
           return cancellationRefundRepository.save(cancellationRefund);
       }).orElseThrow(() -> new RuntimeException("CancellationRefund not found with id " + id));
   }*/

    public void deleteCancellationRefund(Long id) {
        cancellationRefundRepository.deleteById(id);
    }
}
