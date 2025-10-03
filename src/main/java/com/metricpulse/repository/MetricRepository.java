package com.metricpulse.repository;

import com.metricpulse.model.MetricEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MetricRepository extends JpaRepository<MetricEntry, Long> {
    List<MetricEntry> findByTypeAndSource(String type, String source);
}