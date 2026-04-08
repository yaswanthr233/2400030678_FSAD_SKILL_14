import { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import api from "../api/axios";

const Profile = () => {
  const navigate = useNavigate();
  const [profile, setProfile] = useState(null);
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const storedUser = localStorage.getItem("user");

    if (!storedUser) {
      navigate("/login");
      return;
    }

    const user = JSON.parse(storedUser);

    const fetchProfile = async () => {
      try {
        const response = await api.get(`/api/auth/profile/${user.email}`);
        setProfile(response.data);
      } catch (requestError) {
        setError(requestError.response?.data?.message || "Unable to fetch profile.");
      } finally {
        setLoading(false);
      }
    };

    fetchProfile();
  }, [navigate]);

  const handleLogout = () => {
    localStorage.removeItem("user");
    navigate("/login");
  };

  if (loading) {
    return <section className="dashboard-card">Loading profile...</section>;
  }

  return (
    <section className="dashboard-card">
      <div className="dashboard-header">
        <div>
          <p className="eyebrow">Profile</p>
          <h1>User Profile</h1>
          <p>These details are fetched from the Spring Boot backend.</p>
        </div>
        <button className="secondary-button" onClick={handleLogout}>
          Logout
        </button>
      </div>

      {error ? <p className="status error">{error}</p> : null}

      {profile ? (
        <div className="profile-card">
          <div className="profile-row">
            <span>User ID</span>
            <strong>{profile.id}</strong>
          </div>
          <div className="profile-row">
            <span>Name</span>
            <strong>{profile.name}</strong>
          </div>
          <div className="profile-row">
            <span>Email</span>
            <strong>{profile.email}</strong>
          </div>
        </div>
      ) : null}

      <Link className="primary-button inline-button" to="/home">
        Back to Home
      </Link>
    </section>
  );
};

export default Profile;
