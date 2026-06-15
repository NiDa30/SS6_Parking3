package com.example.parking.repository;

import com.example.parking.entity.ParkingTicket;
import com.example.parking.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ParkingTicketRepository extends JpaRepository<ParkingTicket, Long> {
    Optional<ParkingTicket> findFirstByVehicleAndCheckOutTimeIsNullOrderByCheckInTimeDesc(Vehicle vehicle);
}
