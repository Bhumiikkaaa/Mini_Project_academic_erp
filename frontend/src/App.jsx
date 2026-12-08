import { useState } from 'react'
import { googleLogout } from '@react-oauth/google'
import { apiGet } from './api'
import Login from './pages/Login'
import AdminPage from './pages/AdminPage'
import StudentPage from './pages/StudentPage'

export default function App() {
  const [token, setToken] = useState(null)
  const [user, setUser] = useState(null)   // { email, name, role }
  const [error, setError] = useState('')

  async function handleLogin(googleToken) {
    setError('')
    try {
      const me = await apiGet('/api/auth/me', googleToken)
      setToken(googleToken)
      setUser(me)
    } catch (e) {
      setError(e.message)
    }
  }

  function logout() {
    googleLogout()
    setToken(null)
    setUser(null)
  }

  if (!user) {
    return <Login onLogin={handleLogin} error={error} />
  }

  return (
    <div className="container">
      <header className="header">
        <h2>Academic ERP</h2>
        <div>
          <span className="user">{user.name} ({user.role})</span>
          <button onClick={logout}>Logout</button>
        </div>
      </header>

      {user.role === 'ADMIN'
        ? <AdminPage token={token} onSessionExpired={logout} />
        : <StudentPage token={token} onSessionExpired={logout} />}
    </div>
  )
}
