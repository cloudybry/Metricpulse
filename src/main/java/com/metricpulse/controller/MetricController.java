package com.metricpulse.controller;

import com.metricpulse.model.MetricEntry;
import com.metricpulse.repository.MetricRepository;
import com.metricpulse.service.S3ExportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/metrics")
public class MetricController {

    @Autowired
    private MetricRepository repository;

    @Autowired
    private S3ExportService exportService;

    @PostMapping
    public ResponseEntity<?> createMetric(@RequestBody MetricEntry entry) {
        try {
            MetricEntry saved = repository.save(entry);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (Exception e) {
            e.printStackTrace(); // ✅ Shows error in console
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("❌ Failed to save metric: " + e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> getMetrics(@RequestParam(required = false) String type,
                                        @RequestParam(required = false) String source) {
        try {
            List<MetricEntry> result = (type != null && source != null)
                ? repository.findByTypeAndSource(type, source)
                : repository.findAll();
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            e.printStackTrace(); // ✅ Shows error in console
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("❌ Failed to fetch metrics: " + e.getMessage());
        }
    }

    @PostMapping("/export")
    public ResponseEntity<String> exportMetrics() {
        try {
            List<MetricEntry> allMetrics = repository.findAll();
            exportService.exportMetrics(allMetrics);
            return ResponseEntity.ok("✅ Exported metrics to simulated S3");
        } catch (IOException e) {
            e.printStackTrace(); // ✅ Shows error in console
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("❌ Export failed: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace(); // ✅ Shows error in console
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("❌ Unexpected error during export: " + e.getMessage());
        }
    }
}