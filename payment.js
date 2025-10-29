const express = require('express');
const stripe = require('stripe')('REMOVED_KEY');
const app = express();

app.use(express.static('public'));
app.use(express.json());

// Home Page with Payment Button
app.get('/', (req, res) => {
  res.send(`
    <html>
      <body>
        <h2>Buy Sample Product</h2>
        <form action="/create-checkout-session" method="POST">
          <button type="submit">Pay Now (₹100)</button>
        </form>
      </body>
    </html>
  `);
});

// Stripe Checkout Session endpoint
app.post('/create-checkout-session', async (req, res) => {
  const session = await stripe.checkout.sessions.create({
    payment_method_types: ['card'],
    line_items: [{
      price_data: {
        currency: 'inr',
        product_data: {
          name: 'Sample Product',
        },
        unit_amount: 10000, // 100.00 INR (in paise)
      },
      quantity: 1,
    }],
    mode: 'payment',
    success_url: 'http://localhost:3000/success',
    cancel_url: 'http://localhost:3000/cancel',
  });
  res.redirect(303, session.url);
});

app.get('/success', (req, res) => res.send('<h3>Payment Successful!</h3>'));
app.get('/cancel', (req, res) => res.send('<h3>Payment Cancelled.</h3>'));

const PORT = process.env.PORT || 3000;
app.listen(PORT, () => console.log(`Server at http://localhost:${PORT}`));
