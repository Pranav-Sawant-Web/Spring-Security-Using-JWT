import React, { useState, useEffect } from 'react';
import Login from './components/Login';
import Register from './components/Register';
import Dashboard from './components/Dashboard';
import authService from './services/authService';

function App() {
  const [currentView, setCurrentView] = useState('login');
  const [isAuthenticated, setIsAuthenticated] = useState(false);
  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    checkAuthStatus();
  }, []);

  const checkAuthStatus = async () => {
    try {
      const response = await authService.validateToken();
      if (response.success) {
        setIsAuthenticated(true);
        setUser({ username: 'User' });
      }
    } catch (error) {
      console.log('Not authenticated');
    } finally {
      setLoading(false);
    }
  };

  const handleLogin = (username) => {
    setIsAuthenticated(true);
    setUser({ username });
  };

  const handleLogout = () => {
    setIsAuthenticated(false);
    setUser(null);
    setCurrentView('login');
  };

  const handleRegister = (username) => {
    setCurrentView('login');
  };

  if (loading) {
    return (
      <div className="container">
        <div className="dashboard">
          <div className="loading">Loading...</div>
        </div>
      </div>
    );
  }

  if (isAuthenticated) {
    return <Dashboard onLogout={handleLogout} />;
  }

  return (
    <div>
      {currentView === 'login' ? (
        <Login 
          onLogin={handleLogin} 
          onSwitchToRegister={() => setCurrentView('register')} 
        />
      ) : (
        <Register 
          onRegister={handleRegister} 
          onSwitchToLogin={() => setCurrentView('login')} 
        />
      )}
    </div>
  );
}

export default App;
