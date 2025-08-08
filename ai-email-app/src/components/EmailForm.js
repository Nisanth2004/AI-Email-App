import { useState } from 'react';
import axios from 'axios';
import './EmailForm.css'; 

const BASE_URL = 'https://ai-email-latest.onrender.com';

function EmailForm() {
  const [to, setTo] = useState('');
  const [prompt, setPrompt] = useState('');
  const [subject, setSubject] = useState('Generated Email');
  const [body, setBody] = useState('');

  const generateEmail = async () => {
    try {
      const res = await axios.post(`${BASE_URL}/api/generate`, { prompt });
      setBody(res.data);
    } catch (error) {
      alert('Failed to generate email');
    }
  };

  const sendEmail = async () => {
    try {
      await axios.post(`${BASE_URL}/api/send`, { to, subject, body });
      alert('Email sent!');
    } catch (error) {
      alert('Failed to send email');
    }
  };

  return (
    <div className="email-form" style={{ padding: '20px' }}>
      <h2>AI Email Sender</h2>

      <label htmlFor="to">Recipient Email:</label><br />
      <input
        id="to"
        type="email"
        placeholder="Recipient Email"
        value={to}
        onChange={e => setTo(e.target.value)}
      /><br /><br />

      <label htmlFor="subject">Email Subject:</label><br />
      <input
        id="subject"
        type="text"
        placeholder="Email Subject"
        value={subject}
        onChange={e => setSubject(e.target.value)}
      /><br /><br />

      <label htmlFor="prompt">AI Prompt:</label><br />
      <textarea
        id="prompt"
        placeholder="Enter prompt to generate email..."
        value={prompt}
        onChange={e => setPrompt(e.target.value)}
        rows="3"
        cols="50"
      /><br /><br />

      <button onClick={generateEmail}>Generate Email</button><br /><br />

      <label htmlFor="body">Generated Email Body (editable):</label><br />
      <textarea
        id="body"
        rows="10"
        value={body}
        onChange={e => setBody(e.target.value)}
        cols="70"
      /><br /><br />

      <button onClick={sendEmail}>Send Email</button>
    </div>
  );
}

export default EmailForm;
