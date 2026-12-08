import { GoogleLogin } from '@react-oauth/google'

export default function Login({ onLogin, error }) {
  return (
    <div className="login-box">
      <h2>Academic ERP</h2>
      <p>Compute Student Specialisation</p>

      <GoogleLogin
        onSuccess={(res) => onLogin(res.credential)}
        onError={() => alert('Google login failed, please try again')}
      />

      {error && <p className="error">{error}</p>}
    </div>
  )
}
