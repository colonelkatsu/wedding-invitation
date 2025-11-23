package com.colonelkatsu.lifelongJourney.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.colonelkatsu.lifelongJourney.entity.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findAllByOrderByCreatedAtDesc();
}