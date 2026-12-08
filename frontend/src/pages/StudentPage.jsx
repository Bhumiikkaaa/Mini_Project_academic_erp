import { useEffect, useState } from 'react'
import { apiGet } from '../api'
import CreditTable from '../components/CreditTable'

// normal user view: a student sees only their own specialisation
export default function StudentPage({ token, onSessionExpired }) {
  const [data, setData] = useState(null)
  const [error, setError] = useState('')

  useEffect(() => {
    apiGet('/api/student/specialisation', token)
      .then(setData)
      .catch((e) => (e.status === 401 ? onSessionExpired() : setError(e.message)))
  }, [token])

  if (error) return <p className="error">{error}</p>
  if (!data) return <p>Loading...</p>

  return (
    <>
      <h3>My Specialisation</h3>
      <CreditTable student={data} />
    </>
  )
}
