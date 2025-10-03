package com.metricpulse.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.metricpulse.model.MetricEntry;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.List;

@Service
public class S3ExportService {

    public void exportMetrics(List<MetricEntry> metrics) throws IOException {
        String filename = "metrics-" + System.currentTimeMillis() + ".json";
        Path exportPath = Paths.get("exports", filename);
        Files.createDirectories(exportPath.getParent());

        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String json = gson.toJson(metrics);

        Files.write(exportPath, json.getBytes(StandardCharsets.UTF_8));
        System.out.println("✅ Simulated upload to S3: " + exportPath.toAbsolutePath());
    }
}