// App.jsx
import { Routes, Route } from 'react-router-dom';
import Login from './pages/login';
import User from './pages/user';
import Register from './pages/register';
import UsersList from './pages/userlist';

function App() {
  return (
    <Routes>
      <Route path="/" element={<Login/>} />
      <Route path="/user" element={<User />} />
      <Route path="/register" element={<Register />} />
      <Route path="/login" element={<Login />} />
      <Route path="/" element={<User />} />
      <Route path="/userlist" element={<UsersList />} />
    </Routes>
  );
}

export default App;
