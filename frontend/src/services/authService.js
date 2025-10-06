import axios from 'axios';

// point to your current backend port (8090 if you changed it)
const API_URL = 'http://localhost:8090/api/auth';

// send cookies with every request
axios.defaults.withCredentials = true;

class AuthService {
  async login(username, password) {
    const res = await axios.post(`${API_URL}/login`, { username, password });
    return res.data;
  }

  async register(username, email, password) {
    const res = await axios.post(`${API_URL}/register`, { username, email, password });
    return res.data;
  }

  async logout() {
    const res = await axios.post(`${API_URL}/logout`);
    return res.data;
  }

  async validateToken() {
    const res = await axios.get(`${API_URL}/validate`);
    return res.data;
  }
}

const authService = new AuthService();
export default authService; // also resolves the ESLint warning