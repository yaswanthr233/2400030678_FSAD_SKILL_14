import { Link, useNavigate } from "react-router-dom";

const Home = () => {
  const navigate = useNavigate();
  const user = JSON.parse(localStorage.getItem("user"));

  const handleLogout = () => {
    localStorage.removeItem("user");
    navigate("/login");
  };

  return (
    <section className="dashboard-card">
      <div className="dashboard-header">
        <div>
          <p className="eyebrow">Authenticated Session</p>
          <h1>Welcome, {user.name}</h1>
          <p>You are successfully logged in to the Skill-14 authentication app.</p>
        </div>
        <button className="secondary-button" onClick={handleLogout}>
          Logout
        </button>
      </div>

      <div className="dashboard-grid">
        <article className="info-panel">
          <h2>Session Details</h2>
          <p>
            Your basic account data is saved in <code>localStorage</code> after login.
          </p>
          <div className="mini-card">
            <span>Name</span>
            <strong>{user.name}</strong>
          </div>
          <div className="mini-card">
            <span>Email</span>
            <strong>{user.email}</strong>
          </div>
        </article>

        <article className="info-panel accent-panel">
          <h2>Next Step</h2>
          <p>Open your profile page to fetch fresh data from the backend using your email.</p>
          <Link className="primary-button inline-button" to="/profile">
            View Profile
          </Link>
        </article>
      </div>
    </section>
  );
};

export default Home;
