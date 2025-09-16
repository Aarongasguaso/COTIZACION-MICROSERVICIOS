// Productos disponibles (de ejemplo, luego puedes traerlos del microservicio productos)
const productosDisponibles = [
  { id: 1, nombre: "Producto demo", precio: 10.0 },
  { id: 2, nombre: "Laptop", precio: 1200.0 },
  { id: 3, nombre: "Laptop gamer", precio: 1225.0 },
  { id: 1001, nombre: "Producto especial", precio: 25.0 }
];

// Navegación sidebar
document.querySelectorAll('.sidebar a').forEach(link => {
  link.addEventListener('click', e => {
    e.preventDefault();
    document.querySelectorAll('.section').forEach(sec => sec.classList.remove('active'));
    document.querySelectorAll('.sidebar a').forEach(a => a.classList.remove('active'));
    const sectionId = link.dataset.section;
    document.getElementById(sectionId).classList.add('active');
    link.classList.add('active');
    document.getElementById('sectionTitle').textContent = link.textContent;
  });
});

// Eventos de Cotizaciones
document.getElementById('btnFetch').addEventListener('click', fetchQuotations);
document.getElementById('createForm').addEventListener('submit', createQuotation);
document.getElementById('btnAddProducto').addEventListener('click', addProducto);

function updateProductoSelects() {
  document.querySelectorAll('.productoId').forEach(select => {
    select.innerHTML = '';
    productosDisponibles.forEach(p => {
      const opt = document.createElement('option');
      opt.value = p.id;
      opt.textContent = `${p.nombre} ($${p.precio})`;
      select.appendChild(opt);
    });
  });
}
updateProductoSelects();

function showMsg(text, isError=false) {
  const el = document.getElementById('msg');
  el.textContent = text;
  el.className = isError ? 'msg error' : 'msg success';
  setTimeout(()=> el.textContent = '', 5000);
}

async function tryFetch(url, options) {
  try { return await fetch(url, options); } 
  catch (err) { console.error('Fetch error:', err); throw err; }
}

async function fetchQuotations() {
  const baseUrl = document.getElementById('baseUrl').value.trim();
  const endpoint = document.getElementById('endpoint').value.trim();
  if (!baseUrl || !endpoint) { showMsg('Indica baseUrl y endpoint', true); return; }

  const url = baseUrl + endpoint;
  const tbody = document.getElementById('tbody');
  tbody.innerHTML = '<tr><td colspan="5">Cargando...</td></tr>';

  try {
    const res = await tryFetch(url);
    if (!res.ok) {
      tbody.innerHTML = `<tr><td colspan="5" class="muted">No se pudo obtener datos (HTTP ${res.status})</td></tr>`;
      showMsg('Respuesta HTTP ' + res.status, true);
      return;
    }
    const data = await res.json();
    renderTable(data);
  } catch (err) {
    tbody.innerHTML = '<tr><td colspan="5" class="muted">Error de conexión.</td></tr>';
    showMsg('Error de conexión (ver consola).', true);
  }
}

function renderTable(data) {
  const tbody = document.getElementById('tbody');
  tbody.innerHTML = '';
  if (!Array.isArray(data) || data.length === 0) {
    tbody.innerHTML = '<tr><td colspan="5" class="muted">Sin datos</td></tr>';
    return;
  }
  data.forEach(q => {
    const tr = document.createElement('tr');
    tr.innerHTML = `<td>${q.id ?? ''}</td><td>${q.fecha ?? ''}</td><td>${q.cliente?.nombre ?? q.clienteId ?? ''}</td><td>${q.estado ?? ''}</td><td>${q.total ?? ''}</td>`;
    tbody.appendChild(tr);
  });
}

function addProducto() {
  const container = document.getElementById('productosContainer');
  const div = document.createElement('div');
  div.className = 'producto';
  div.innerHTML = `
    <select class="productoId" required></select>
    <input class="cantidad" type="number" min="1" required />
  `;
  container.appendChild(div);
  updateProductoSelects();
  div.querySelector('.cantidad').addEventListener('input', calcularTotal);
  div.querySelector('.productoId').addEventListener('change', calcularTotal);
}

function calcularTotal() {
  let total = 0;
  document.querySelectorAll('#productosContainer .producto').forEach(div => {
    const id = parseInt(div.querySelector('.productoId').value);
    const cant = parseInt(div.querySelector('.cantidad').value);
    const prod = productosDisponibles.find(p => p.id === id);
    if (prod && cant) total += prod.precio * cant;
  });
  document.getElementById('totalDisplay').textContent = total.toFixed(2);
}

async function createQuotation(e) {
  e.preventDefault();
  const baseUrl = document.getElementById('baseUrl').value.trim();
  const endpoint = document.getElementById('endpoint').value.trim();
  const clientId = parseInt(document.getElementById('clientId').value.trim());
  if (!baseUrl || !endpoint) { showMsg('Indica baseUrl y endpoint', true); return; }
  if (!clientId) { showMsg('Cliente ID es obligatorio', true); return; }

  const productos = [];
  document.querySelectorAll('#productosContainer .producto').forEach(div => {
    const productoId = parseInt(div.querySelector('.productoId').value);
    const cantidad = parseInt(div.querySelector('.cantidad').value);
    if (productoId && cantidad) productos.push({ productoId, cantidad });
  });
  if (productos.length === 0) { showMsg('Debes añadir al menos un producto', true); return; }

  const total = parseFloat(document.getElementById('totalDisplay').textContent);
  const payload = { clienteId: clientId, productos, total };
  const url = baseUrl + endpoint;

  try {
    const res = await tryFetch(url, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(payload)
    });
    if (!res.ok) {
      const text = await res.text();
      showMsg('Creación fallida: ' + res.status + ' ' + text, true);
      return;
    }
    const body = await res.json();
    document.getElementById('createResult').textContent = 'Creado: ' + (body.id ?? JSON.stringify(body));
    showMsg('Cotización creada correctamente');
    fetchQuotations();
  } catch (err) {
    showMsg('Error al crear cotización (ver consola)', true);
  }
}

document.querySelectorAll('#productosContainer .producto .cantidad, #productosContainer .producto .productoId')
  .forEach(el => el.addEventListener('input', calcularTotal));
