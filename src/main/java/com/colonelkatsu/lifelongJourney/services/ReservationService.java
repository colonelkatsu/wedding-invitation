package com.colonelkatsu.lifelongJourney.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.colonelkatsu.lifelongJourney.entity.Reservation;
import com.colonelkatsu.lifelongJourney.repositories.ReservationRepository;

@Service
public class ReservationService {
    @Autowired
    private ReservationRepository reservationRepository;

    public List<Reservation> findAllByOrderByCreatedAtDesc() {
        return reservationRepository.findAllByOrderByCreatedAtDesc();
    }

    public Reservation save(Reservation reservation) {

        reservation.setCreatedAt(LocalDateTime.now());
        return reservationRepository.save(reservation);

    }
}
