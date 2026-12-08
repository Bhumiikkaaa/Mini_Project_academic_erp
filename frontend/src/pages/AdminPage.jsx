import { useEffect, useState } from 'react'
import { apiGet } from '../api'
import CreditTable from '../components/CreditTable'

// admin view: specialisation of all students, with filters
export default function AdminPage({ token, onSessionExpired }) {
  const [domains, setDomains] = useState([])
  const [specialisations, setSpecialisations] = useState([])

  const [domainId, setDomainId] = useState('')
  const [specialisationId, setSpecialisationId] = useState('')
  const [onlySpecialised, setOnlySpecialised] = useState(false)

  const [students, setStudents] = useState([])
  const [selected, setSelected] = useState(null)
  const [searchId, setSearchId] = useState('')
  const [error, setError] = useState('')

  function handleError(e) {
    if (e.status === 401) onSessionExpired()
    else setError(e.message)
  }

  // load dropdown values once
  useEffect(() => {
    apiGet('/api/admin/domains', token).then(setDomains).catch(handleError)
    apiGet('/api/admin/specialisations', token).then(setSpecialisations).catch(handleError)
  }, [token])

  // reload the list whenever a filter changes
  useEffect(() => {
    const params = new URLSearchParams()
    if (domainId) params.append('domainId', domainId)
    if (specialisationId) params.append('specialisationId', specialisationId)
    if (onlySpecialised) params.append('onlySpecialised', 'true')

    setError('')
    apiGet('/api/admin/students/specialisations?' + params, token)
      .then(setStudents)
      .catch(handleError)
  }, [domainId, specialisationId, onlySpecialised, token])

  function searchStudent(e) {
    e.preventDefault()
    setError('')
    if (!searchId.trim()) {
      setError('Please enter a student id')
      return
    }
    apiGet('/api/admin/students/' + encodeURIComponent(searchId.trim()) + '/specialisation', token)
      .then(setSelected)
      .catch((err) => {
        setSelected(null)
        handleError(err)
      })
  }

  return (
    <>
      <h3>Student Specialisations</h3>

      <div className="filters">
        <label>
          Domain
          <select value={domainId} onChange={(e) => setDomainId(e.target.value)}>
            <option value="">All</option>
            {domains.map((d) => <option key={d.id} value={d.id}>{d.name}</option>)}
          </select>
        </label>

        <label>
          Specialisation
          <select value={specialisationId} onChange={(e) => setSpecialisationId(e.target.value)}>
            <option value="">All</option>
            {specialisations.map((s) => <option key={s.id} value={s.id}>{s.name}</option>)}
          </select>
        </label>

        <label className="checkbox">
          <input
            type="checkbox"
            checked={onlySpecialised}
            onChange={(e) => setOnlySpecialised(e.target.checked)}
          />
          Only students with a specialisation
        </label>

        <form onSubmit={searchStudent} className="search">
          <input
            placeholder="Student id"
            value={searchId}
            onChange={(e) => setSearchId(e.target.value)}
          />
          <button type="submit">Find</button>
        </form>
      </div>

      {error && <p className="error">{error}</p>}

      <table>
        <thead>
          <tr>
            <th>Id</th>
            <th>Roll No.</th>
            <th>Name</th>
            <th>Domain</th>
            <th>Specialisation</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          {students.length === 0 && (
            <tr><td colSpan="6">No students match these filters</td></tr>
          )}
          {students.map((s) => (
            <tr key={s.studentId}>
              <td>{s.studentId}</td>
              <td>{s.rollNumber}</td>
              <td>{s.name}</td>
              <td>{s.domain}</td>
              <td>{s.specialisations.length ? s.specialisations.join(', ') : '-'}</td>
              <td><button onClick={() => setSelected(s)}>Details</button></td>
            </tr>
          ))}
        </tbody>
      </table>

      {selected && <CreditTable student={selected} />}
    </>
  )
}
