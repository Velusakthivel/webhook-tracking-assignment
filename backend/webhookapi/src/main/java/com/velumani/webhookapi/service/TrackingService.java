package com.velumani.webhookapi.service;

import com.velumani.webhookapi.model.AirWebhookRequest;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TrackingService {

    private final Map<String, AirWebhookRequest> storage = new HashMap<>();

    public AirWebhookRequest save(AirWebhookRequest request) {
        storage.put(request.getAwbNumber(), request);
        return request;
    }

    public List<AirWebhookRequest> getAll() {
        return new ArrayList<>(storage.values());
    }

    public Optional<AirWebhookRequest> getByAwb(String awbNumber) {
        return Optional.ofNullable(storage.get(awbNumber));
    }
}