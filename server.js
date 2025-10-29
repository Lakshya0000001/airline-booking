const http = require('http');
const server = http.createServer((req, res) => {
  res.statusCode = 200;
  res.setHeader('Content-Type', 'text/html');

  const homePage = `
  <!DOCTYPE html>
  <html lang="en">
  <head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Airline Ticket Booking | Home</title>
    <style>
      body {
        font-family: Arial, sans-serif;
        background-color: #f6f8fa;
        margin: 0;
        padding: 0;
      }
      header {
        background: #1976d2;
        color: white;
        padding: 16px 0;
        text-align: center;
      }
      nav {
        background: #1565c0;
        padding: 10px 0;
        text-align: center;
      }
      nav a {
        color: #f4f4f4;
        text-decoration: none;
        margin: 0 15px;
        font-weight: bold;
      }
      nav a:hover {
        text-decoration: underline;
      }
      main {
        padding: 20px;
        text-align: center;
      }
      .button {
        background: #1976d2;
        color: white;
        border: none;
        padding: 10px 20px;
        border-radius: 3px;
        cursor: pointer;
        margin-top: 20px;
      }
      .button:hover {
        background: #1565c0;
      }
      footer {
        background: #1976d2;
        color: white;
        position: fixed;
        bottom: 0;
        width: 100%;
        padding: 10px 0;
        text-align: center;
      }
    </style>
  </head>
  <body>
    <header>
      <h1>Welcome to Airline Ticket Booking</h1>
    </header>
    <nav>
      <a href="/">Home</a>
      <a href="#">Book Ticket</a>
      <a href="#">About</a>
      <a href="#">Contact</a>
    </nav>
    <main>
      <p>This is a simple home page powered by Node.js.<br>Start building your airline app by adding booking features!</p>
      <button class="button" onclick="alert('Booking feature coming soon!')">Book a Ticket</button>
    </main>
    <footer>
      &copy; 2025 Airline Ticket Booking Demo
    </footer>
  </body>
  </html>
  `;

  res.end(homePage);
});

const PORT = process.env.PORT || 3000;
server.listen(PORT, () => {
  console.log(`Server running at http://localhost:${PORT}`);
});
