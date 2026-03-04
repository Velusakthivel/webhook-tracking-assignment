package com.velumani.webhookapi.model;

import java.util.List;

public class AirWebhookRequest {

    private String awbNumber;
    private String trackingStatus;
    private String origin;
    private String destination;
    private String pieces;
    private String weight;

    private List<String> remarks;
    private List<FlightDetail> flightsEtdEta;
    private List<EventDetail> events;

    public AirWebhookRequest() {
    }

    public String getAwbNumber() {
        return awbNumber;
    }

    public void setAwbNumber(String awbNumber) {
        this.awbNumber = awbNumber;
    }

    public String getTrackingStatus() {
        return trackingStatus;
    }

    public void setTrackingStatus(String trackingStatus) {
        this.trackingStatus = trackingStatus;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getPieces() {
        return pieces;
    }

    public void setPieces(String pieces) {
        this.pieces = pieces;
    }

    public String getWeight() {
        return weight;
    }

    public void setWeight(String weight) {
        this.weight = weight;
    }

    public List<String> getRemarks() {
        return remarks;
    }

    public void setRemarks(List<String> remarks) {
        this.remarks = remarks;
    }

    public List<FlightDetail> getFlightsEtdEta() {
        return flightsEtdEta;
    }

    public void setFlightsEtdEta(List<FlightDetail> flightsEtdEta) {
        this.flightsEtdEta = flightsEtdEta;
    }

    public List<EventDetail> getEvents() {
        return events;
    }

    public void setEvents(List<EventDetail> events) {
        this.events = events;
    }
}