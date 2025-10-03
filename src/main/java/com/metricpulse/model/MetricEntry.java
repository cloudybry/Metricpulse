package com.metricpulse.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;

import java.util.Map;

@Entity
@Table(name = "metric_entry")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MetricEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Auto-generated unique ID for the metric")
    private Long id;

    @Schema(description = "Source of the metric, e.g., 'frontend', 'backend'")
    @Column(name = "source", nullable = false)
    private String source;

    @Schema(description = "Type of metric, e.g., 'click', 'load', 'error'")
    @Column(name = "type", nullable = false)
    private String type;

    @Schema(description = "Numeric value of the metric")
    @Column(name = "metric_value", nullable = false) // ✅ Avoids SQL keyword conflict
    private double value;

    @ElementCollection
    @CollectionTable(name = "metric_tags", joinColumns = @JoinColumn(name = "metric_id"))
    @MapKeyColumn(name = "tag_key")
    @Column(name = "tag_value")
    @Schema(description = "Key-value tags for additional context")
    private Map<String, String> tags;
}