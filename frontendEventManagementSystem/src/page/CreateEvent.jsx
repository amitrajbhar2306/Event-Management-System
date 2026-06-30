//  import React, { useState } from "react";
// import axios from "axios";
// import { useNavigate } from "react-router-dom";

// const CreateEvent = () => {

//     const navigate = useNavigate();

//     const [event, setEvent] = useState({
//         eventName: "",
//         eventDate: "",
//         location: "",
//         details: ""
//     });

//     const handleChange = (e) => {
//         setEvent({
//             ...event,
//             [e.target.name]: e.target.value
//         });
//     };

//     const handleSubmit = async (e) => {

//         e.preventDefault();

//         try {

//             // const res = await axios.post(
//             //     "http://localhost:8080/api/events",
//             //     event
//             // );

//             const username = localStorage.getItem("username");
//             const password = localStorage.getItem("password");

//             await axios.post(
//              "http://localhost:8080/api/events",
//                event,
//             {
//             auth: {
//                 username,
//                 password
//         }
//     }
// );

//             alert("Event Created Successfully");

// setEvent({
//     eventName: "",
//     eventDate: "",
//     location: "",
//     details: ""
// });

//             // Optional
//             // navigate("/admin");

//         } catch (err) {

//             console.log(err);

//             alert(err.response?.data || "Unable to create event");
//         }

//     };

//     return (

//         <div className="container">

//             <form onSubmit={handleSubmit}>

//                 <h2>Create New Event</h2>

//                 <label>Event Name</label>

//                 <input
//                     type="text"
//                     name="eventName"
//                     value={event.eventName}
//                     onChange={handleChange}
//                 />

//                 <br /><br />

//                 <label>Event Date</label>

//                 <input
//                     type="date"
//                     name="eventDate"
//                     value={event.eventDate}
//                     onChange={handleChange}
//                 />

//                 <br /><br />

//                 <label>Event Location</label>

//                 <input
//                     type="text"
//                     name="location"
//                     value={event.location}
//                     onChange={handleChange}
//                 />

//                 <br /><br />

//                 <label>Event Details</label>
// {/* 
//                 <textarea
//                     rows="5"
//                     name="description"
//                     value={event.description}
//                     onChange={handleChange}
//                 /> */}

//                 <textarea
//     rows="5"
//     name="details"
//     value={event.details}
//     onChange={handleChange}
// />

//                 <br /><br />

//                 <button type="submit">

//                     Create Event

//                 </button>

//             </form>

//         </div>

//     );

// };

// export default CreateEvent;





import React, { useState } from "react";
import axios from "axios";

const CreateEvent = () => {

    const [event, setEvent] = useState({
        eventName: "",
        eventDate: "",
        location: "",
        details: ""
    });

    const handleChange = (e) => {
        setEvent({
            ...event,
            [e.target.name]: e.target.value
        });
    };

    const handleSubmit = async (e) => {

        e.preventDefault();

    

        try {

      const token = localStorage.getItem("token");

      const res = await axios.post(
       "http://localhost:8080/api/events",
        event,
    {
        headers: {
            Authorization: `Bearer ${token}`
        }
    }
);

// alert(res.data);

            alert(res.data ? "Event Created Successfully" : "Event Created");

            setEvent({
                eventName: "",
                eventDate: "",
                location: "",
                details: ""
            });

        } catch (err) {

            console.log("Status:", err.response?.status);
            console.log("Data:", err.response?.data);
            console.log(err);

            alert(err.response?.data || "Unable to create event");
        }
    };

    return (

        <div className="container">

            <form onSubmit={handleSubmit}>

                <h2>Create Event</h2>

                <div>

                    <label>Event Name</label>

                    <br />

                    <input
                        type="text"
                        name="eventName"
                        value={event.eventName}
                        onChange={handleChange}
                        required
                    />

                </div>

                <br />

                <div>

                    <label>Event Date</label>

                    <br />

                    <input
                        type="date"
                        name="eventDate"
                        value={event.eventDate}
                        onChange={handleChange}
                        required
                    />

                </div>

                <br />

                <div>

                    <label>Location</label>

                    <br />

                    <input
                        type="text"
                        name="location"
                        value={event.location}
                        onChange={handleChange}
                        required
                    />

                </div>

                <br />

                <div>

                    <label>Details</label>

                    <br />

                    <textarea
                        name="details"
                        rows="5"
                        value={event.details}
                        onChange={handleChange}
                        required
                    />

                </div>

                <br />

                <button type="submit">
                    Create Event
                </button>

            </form>

        </div>

    );
};

export default CreateEvent;
