import React, { useState, useEffect } from 'react';
import authService from '../services/authService';

const Dashboard = ({ onLogout }) => {
  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    validateUser();
  }, []);

  const validateUser = async () => {
    try {
      const response = await authService.validateToken();
      if (response.success) {
        setUser({ username: 'User' }); // In a real app, you'd get this from the token
      } else {
        setError('Session expired. Please login again.');
        setTimeout(() => {
          onLogout();
        }, 2000);
      }
    } catch (error) {
      setError('Session validation failed. Please login again.');
      setTimeout(() => {
        onLogout();
      }, 2000);
    } finally {
      setLoading(false);
    }
  };

  const handleLogout = async () => {
    try {
      await authService.logout();
    } catch (error) {
      console.error('Logout error:', error);
    } finally {
      onLogout();
    }
  };

  if (loading) {
    return (
      <div className="container">
        <div className="dashboard">
          <div className="loading">Validating session...</div>
        </div>
      </div>
    );
  }

  if (error) {
    return (
      <div className="container">
        <div className="dashboard">
          <div className="error">{error}</div>
        </div>
      </div>
    );
  }

  return (
    <div className="container">
      <div className="dashboard">
        <h1>Welcome to Dashboard!</h1>
        <p>You have successfully logged in.</p>
        <p>Your JWT token is stored securely in an HTTP-only cookie.</p>
        <p>This token is automatically sent with each request to the backend.</p>
        
        <div style={{ marginTop: '30px' }}>
          <button className="logout-btn" onClick={handleLogout}>
            Logout
          </button>
        </div>
      </div>
    </div>
  );
};

export default Dashboard;
