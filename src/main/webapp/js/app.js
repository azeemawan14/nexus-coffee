// Browser-side preview only: the Java servlet calculates the authoritative total.
const drink = document.querySelector('#drink');
const qtyLabel = document.querySelector('#qty');
const unitPrice = document.querySelector('#unitPrice');
const total = document.querySelector('#total');
const result = document.querySelector('#result');
const payButton = document.querySelector('#pay');
let quantity = 1;
function formatCents(cents) { return '$' + (cents / 100).toFixed(2); }
function update() {
  const price = Number(drink.selectedOptions[0].dataset.cents);
  qtyLabel.textContent = quantity;
  unitPrice.textContent = formatCents(price);
  total.textContent = formatCents(price * quantity);
  result.textContent = '';
}
document.querySelector('#minus').addEventListener('click', () => { quantity = Math.max(1, quantity - 1); update(); });
document.querySelector('#plus').addEventListener('click', () => { quantity = Math.min(20, quantity + 1); update(); });
drink.addEventListener('change', update);
payButton.addEventListener('click', async () => {
  payButton.disabled = true;
  result.textContent = 'Submitting to Java server...';
  try {
    const body = new URLSearchParams({ drink: drink.value, quantity: String(quantity) });
    const response = await fetch('order', { method: 'POST', body });
    const data = await response.json();
    if (!response.ok) throw new Error(data.error || 'Order failed');
    result.textContent = data.message + ' — ' + data.quantity + ' × ' + data.drink + ' = ' + formatCents(data.totalCents);
  } catch (error) { result.textContent = 'Error: ' + error.message; }
  finally { payButton.disabled = false; }
});
update();
