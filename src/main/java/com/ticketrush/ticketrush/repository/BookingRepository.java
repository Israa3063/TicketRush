package com.ticketrush.ticketrush.repository;
import com.ticketrush.ticketrush.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BookingRepository extends JpaRepository<Booking,Long> { }
