// shows how many credits a student has in each specialisation
export default function CreditTable({ student }) {
  return (
    <div className="card">
      <h3>{student.name} ({student.rollNumber})</h3>
      <p>Domain: {student.domain}</p>
      <p>
        Specialisation:{' '}
        <b>{student.specialisations.length ? student.specialisations.join(', ') : 'None yet'}</b>
      </p>

      {student.creditBreakdown.length === 0 ? (
        <p>No courses with a specialisation selected yet.</p>
      ) : (
        <table>
          <thead>
            <tr>
              <th>Specialisation</th>
              <th>Credits earned</th>
              <th>Needed (more than)</th>
              <th>Status</th>
            </tr>
          </thead>
          <tbody>
            {student.creditBreakdown.map((c) => (
              <tr key={c.specialisationId}>
                <td>{c.specialisationName}</td>
                <td>{c.credits}</td>
                <td>{c.creditsRequired}</td>
                <td className={c.achieved ? 'yes' : 'no'}>
                  {c.achieved ? 'Achieved' : 'Not yet'}
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  )
}
