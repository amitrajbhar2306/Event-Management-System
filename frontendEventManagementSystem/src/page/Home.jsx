import React, { useEffect, useState } from "react";
import axios from "axios";

const Home = () => {

    const [events, setEvents] = useState([]);

    useEffect(() => {
        fetchEvents();
    }, []);

    const fetchEvents = async () => {
        try {
            const res = await axios.get("http://localhost:8080/api/events");
            setEvents(res.data);
        } catch (err) {
            console.log(err);
        }
    };



    const bookEvent = async (eventId) => {

    const userId = localStorage.getItem("userId");

    try {

     const token = localStorage.getItem("token");

await axios.post(
    `http://localhost:8080/api/bookings/${userId}/${eventId}`,
    {},
    {
        headers:{
            Authorization:`Bearer ${token}`
        }
    }
);

        alert(res.data);

    } catch (err) {

        alert(err.response?.data);

    }
};

// const bookEvent = async (eventId) => {

//     const userId = localStorage.getItem("userId");
//     const token = localStorage.getItem("token");

//     try {

//         const res = await axios.post(
//             `http://localhost:8080/api/bookings/${userId}/${eventId}`,
//             {},
//             {
//                 headers: {
//                     Authorization: `Bearer ${token}`
//                 }
//             }
//         );

//         alert(res.data);

//     } catch (err) {

//         console.log(err);

//         alert(err.response?.data || err.message);

//     }
// };

    return (
        <div className="container">

            <h2>Available Events</h2>

            <table border="1">

                <thead>
                    <tr>
                        <th>Event Name</th>
                        <th>Date</th>
                        <th>Location</th>
                        <th>Description</th>
                        <th>Action</th>
                    </tr>
                </thead>

                <tbody>

                    {
                        events.map((event) => (

                            <tr key={event.id}>

                                <td>{event.eventName}</td>

                                <td>{event.eventDate}</td>

                                <td>{event.location}</td>

                                <td>{event.details}</td>

                                <td>
                                    <button
                                        onClick={() => bookEvent(event.id)}
                                    >
                                        Book Now
                                    </button>
                                </td>

                            </tr>

                        ))
                    }

                </tbody>

            </table>

        </div>
    );
};

export default Home;