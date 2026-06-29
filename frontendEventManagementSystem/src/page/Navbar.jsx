import { useNavigate } from "react-router-dom";

const Navbar = () => {

    const navigate = useNavigate();

    const handleLogout = () => {

        localStorage.removeItem("token");
        localStorage.removeItem("userId");
        localStorage.removeItem("role");
        localStorage.removeItem("username");

        navigate("/login");
    };

    return (
        <nav>

            <h2>Event Management System</h2>

            <button onClick={handleLogout}>
                Logout
            </button>

        </nav>
    );
};

export default Navbar;