package com.velumani.webhookapi.controller;

import com.velumani.webhookapi.model.AirWebhookRequest;
import com.velumani.webhookapi.service.TrackingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api")
public class WebhookController {

    private final TrackingService trackingService;

    public WebhookController(TrackingService trackingService) {
        this.trackingService = trackingService;
    }

    // POST /api/webhook/air
    @PostMapping("/webhook/air")
    public ResponseEntity<?> receiveWebhook(@RequestBody AirWebhookRequest request) {

        if (request.getAwbNumber() == null || request.getTrackingStatus() == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "awbNumber and trackingStatus are required"));
        }

        trackingService.save(request);

        return ResponseEntity.ok(
                Map.of(
                        "status", "Received",
                        "awbNumber", request.getAwbNumber()));
    }

    // GET /api/tracking
    @GetMapping("/tracking")
    public List<AirWebhookRequest> getAllTracking() {
        return trackingService.getAll();
    }

    // GET /api/tracking/{awbNumber}
    @GetMapping("/tracking/{awbNumber}")
    public ResponseEntity<?> getByAwb(@PathVariable String awbNumber) {

        return trackingService.getByAwb(awbNumber)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(404)
                        .body(Map.of("error", "AWB not found")));
    }
}
