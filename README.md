# Webhook Tracking Assignment

## Overview

This project implements a Webhook API and React frontend to receive and display Air Waybill (AWB) tracking data.

The system accepts webhook payloads containing shipment tracking details, stores them in memory, and provides APIs to retrieve the data. The React frontend fetches this information and displays shipment summaries, flight details, and event history.

---

## Tech Stack

Backend

* Spring Boot
* REST API
* In-memory data storage

Frontend

* React (Vite)
* Axios for API requests
* Simple UI for tracking display

---

## Backend APIs

### POST /webhook/air

Accepts webhook payload and stores tracking data.

Validation:

* awbNumber
* trackingStatus

Returns:

```
{
  "awbNumber": "176-25370774",
  "status": "Received"
}
```

---

### GET /tracking

Returns all stored tracking records.

---

### GET /tracking/{awbNumber}

Returns tracking data for a specific AWB number.

Returns **404 if AWB is not found**.

---

## Frontend Features

The React UI displays:

### AWB Summary

* AWB Number
* Tracking Status
* Origin
* Destination
* Pieces
* Weight

### Flights Table

Shows flight schedule information including:

* Flight Number
* Origin
* Destination
* ETD
* ETA

### Events Table

Displays shipment milestones such as:

* Gate In
* Date
* Station
* Pieces
* Weight

---

## Running the Backend

Navigate to backend folder:

```
cd backend/webhookapi
```

Run Spring Boot application:

```
mvn spring-boot:run
```

Server runs on:

```
http://localhost:8080
```

---

## Running the Frontend

Navigate to frontend folder:

```
cd frontend
```

Install dependencies:

```
npm install
```

Start React app:

```
npm run dev
```

Frontend runs on:

```
http://localhost:5173
```

---

## Example Webhook Payload

```
{
 "awbNumber": "176-25370774",
 "trackingStatus": "Delivered",
 "origin": "AMD",
 "destination": "RUH",
 "pieces": "9",
 "weight": "117"
}
```

---

## Project Structure

```
webhook-tracking-assignment
│
├── backend
│   └── Spring Boot Webhook API
│
├── frontend
│   └── React Tracking UI
│
└── README.md
```

---

## Author

Velumani S
