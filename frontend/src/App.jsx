import { useEffect, useState } from "react";

function App() {
  const [data, setData] = useState([]);

  useEffect(() => {
    fetch("http://localhost:8080/api/tracking")
      .then((res) => res.json())
      .then((result) => setData(result))
      .catch((err) => console.error("Error fetching data:", err));
  }, []);

  return (
    <div style={{ padding: "20px", fontFamily: "Arial" }}>
      <h1>AWB Tracking Dashboard</h1>

      {data.length === 0 && <p>No tracking data available</p>}

      {data.map((awb, index) => (
        <div
          key={index}
          style={{
            marginBottom: "40px",
            padding: "20px",
            border: "1px solid #ccc",
            borderRadius: "8px"
          }}
        >
          <h2>AWB Summary</h2>
          <p><strong>AWB:</strong> {awb.awbNumber}</p>
          <p><strong>Status:</strong> {awb.trackingStatus}</p>
          <p><strong>Origin:</strong> {awb.origin}</p>
          <p><strong>Destination:</strong> {awb.destination}</p>
          <p><strong>Pieces:</strong> {awb.pieces}</p>
          <p><strong>Weight:</strong> {awb.weight}</p>

          <h3>Flights</h3>
          <table border="1" cellPadding="5" style={{ marginBottom: "20px" }}>
            <thead>
              <tr>
                <th>Flight</th>
                <th>Date</th>
                <th>Origin</th>
                <th>Destination</th>
                <th>ETD</th>
                <th>ETA</th>
              </tr>
            </thead>
            <tbody>
              {awb.flightsEtdEta?.map((flight, i) => (
                <tr key={i}>
                  <td>{flight.flightNumber}</td>
                  <td>{flight.flightDate}</td>
                  <td>{flight.origin}</td>
                  <td>{flight.destination}</td>
                  <td>{flight.etd}</td>
                  <td>{flight.eta}</td>
                </tr>
              ))}
            </tbody>
          </table>

          <h3>Events</h3>
          <table border="1" cellPadding="5">
            <thead>
              <tr>
                <th>Milestone</th>
                <th>Date</th>
                <th>Origin</th>
                <th>Station</th>
                <th>Pieces</th>
                <th>Weight</th>
              </tr>
            </thead>
            <tbody>
              {awb.events?.map((event, i) => (
                <tr key={i}>
                  <td>{event.milestone}</td>
                  <td>{event.date}</td>
                  <td>{event.origin}</td>
                  <td>{event.station}</td>
                  <td>{event.pieces}</td>
                  <td>{event.weight}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      ))}
    </div>
  );
}

export default App;