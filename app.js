const express = require('express');
const app = express();

// Middleware to parse POST form data
app.use(express.urlencoded({ extended: true }));

// Route: Serve the form
app.get('/', (req, res) => {
  res.send(`
    <html>
      <head><title>Contact Form</title></head>
      <body>
        <h2>Contact Form</h2>
        <form action="/submit" method="POST">
          <label>Name: <input type="text" name="name" required></label><br><br>
          <label>Email: <input type="email" name="email" required></label><br><br>
          <button type="submit">Submit</button>
        </form>
      </body>
    </html>
  `);
});

// Route: Handle form submission
app.post('/submit', (req, res) => {
  const { name, email } = req.body;
  res.send(`
    <html>
      <head><title>Submitted!</title></head>
      <body>
        <h2>Thanks, ${name}!</h2>
        <p>We received your email (${email}).</p>
        <a href="/">Go Back</a>
      </body>
    </html>
  `);
});

const PORT = process.env.PORT || 3000;
app.listen(PORT, () => console.log(`Express server running at http://localhost:${PORT}`));
