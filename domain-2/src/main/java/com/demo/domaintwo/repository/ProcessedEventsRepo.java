package com.demo.domaintwo.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.appshared.ProcessedEvents;

public interface ProcessedEventsRepo extends JpaRepository<ProcessedEvents, UUID>{

}
