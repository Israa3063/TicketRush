package com.ticketrush.ticketrush.repository;
import com.ticketrush.ticketrush.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;
public interface EventRepository extends JpaRepository<Event,Long> { }
