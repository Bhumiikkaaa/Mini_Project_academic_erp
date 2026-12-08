const API_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080'

// GET request with the Google token; throws an Error with the backend message on failure
export async function apiGet(path, token) {
  let res
  try {
    res = await fetch(API_URL + path, {
      headers: { Authorization: 'Bearer ' + token },
    })
  } catch {
    throw new Error('Cannot reach the server. Is the backend running?')
  }

  if (!res.ok) {
    let message = 'Request failed (' + res.status + ')'
    try {
      const body = await res.json()
      if (body.message) message = body.message
    } catch {
      // response had no JSON body, keep the default message
    }
    const err = new Error(message)
    err.status = res.status
    throw err
  }
  return res.json()
}
