 import React, { useEffect, useState } from "react";
import axios from "axios";

const AdminDashboard = () => {

    const [events, setEvents] = useState([]);
    const [users, setUsers] = useState([]);
    const [selectedEvent, setSelectedEvent] = useState("");

    const token = localStorage.getItem("token");

    useEffect(() => {
        fetchEvents();
    }, []);

    const fetchEvents = async () => {

        try {

            const res = await axios.get(
                "http://localhost:8080/api/events",
                {
                    headers: {
                        Authorization: `Bearer ${token}`
                    }
                }
            );

            setEvents(res.data);

        } catch (err) {

            console.log(err);
            alert(err.response?.data || err.message);

        }

    };

    const viewUsers = async (eventId, eventName) => {

        try {

            const res = await axios.get(
                `http://localhost:8080/api/bookings/event/${eventId}`,
                {
                    headers: {
                        Authorization: `Bearer ${token}`
                    }
                }
            );

            setUsers(res.data);
            setSelectedEvent(eventName);

        } catch (err) {

            console.log(err);
            alert(err.response?.data || err.message);

        }

    };

    return (

        <div className="container">

            <h2>Event Management</h2>

            <table border="1">

                <thead>

                    <tr>
                        <th>Event Name</th>
                        <th>Date</th>
                        <th>Location</th>
                        <th>View Users</th>
                    </tr>

                </thead>

                <tbody>

                    {
                        events.map((event) => (

                            <tr key={event.id}>

                                <td>{event.eventName}</td>
                                <td>{event.eventDate}</td>
                                <td>{event.location}</td>

                                <td>

                                    <button
                                        onClick={() =>
                                            viewUsers(
                                                event.id,
                                                event.eventName
                                            )
                                        }
                                    >
                                        View Users
                                    </button>

                                </td>

                            </tr>

                        ))
                    }

                </tbody>

            </table>

            <br />

            {

                selectedEvent && (

                    <>

                        <h3>
                            Users Registered for {selectedEvent}
                        </h3>

                        {

                            users.length === 0 ?

                                <p>No Users Registered</p>

                                :

                                <ul>

                                    {

                                        users.map((booking) => (

                                            <li key={booking.id}>

                                                {booking.user.username}

                                            </li>

                                        ))

                                    }

                                </ul>

                        }

                    </>

                )

            }

        </div>

    );

};

export default AdminDashboard;