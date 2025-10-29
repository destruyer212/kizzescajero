// =================== DATOS DE PRODUCTOS ===================
const productosData = [
  { id: 1, nombre: "Café Expreso", precio: 6.50, img: "https://imag.bonviveur.com/cafe-expreso-casero.jpg", stock: 50 },
  { id: 2, nombre: "Café Latte", precio: 9.00, img: "https://cdn7.kiwilimon.com/recetaimagen/36986/640x640/46349.jpg.webp", stock: 40 },
  { id: 3, nombre: "Cappuccino", precio: 9.50, img: "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRSomsR2gPxWTtl6O9i-mRR0cjnXtP5yDi3eA&s", stock: 45 },
  { id: 4, nombre: "Frappuccino Vainilla", precio: 13.00, img: "https://www.starbucks.es/sites/starbucks-es-pwa/files/styles/c10_2_col_text_560x467/public/2021-11/Vanilla%20Cream%20Frappuccino%C2%AE%20.jpeg.webp?itok=Tm-YxKk2", stock: 30 },
  { id: 5, nombre: "Muffin Chocolate", precio: 7.50, img: "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQnPMGpiRvXGWy1J2Iz9TOvkvTlGEThyElfLg&s", stock: 25 },
  { id: 6, nombre: "Cookie Avena", precio: 4.50, img: "https://sabelatierra.com/wp-content/uploads/2020/12/avena-cookies.jpg", stock: 28 },
  { id: 7, nombre: "Té Chai Latte", precio: 8.50, img: "https://www.splenda.com/wp-content/themes/bistrotheme/assets/recipe-images/vanilla-chai-latte.jpg", stock: 20 },
  { id: 8, nombre: "Sándwich Pollo", precio: 14.00, img: "https://imag.bonviveur.com/sandwich-de-pollo.jpg", stock: 18 },
  { id: 9, nombre: "Smoothie Fresa", precio: 12.00, img: "https://mx.boost.com/sites/g/files/lpfasj161/files/2024-05/SMOOTHIE_FRESA.jpg", stock: 22 },
  { id: 10, nombre: "Agua Mineral", precio: 3.00, img: "https://img.freepik.com/vector-premium/vaso-burbujas-agua-producto-bebida-agua-mineral-natural-aislado_176411-692.jpg", stock: 60 }
];

let carrito = [];

// =================== ELEMENTOS DEL DOM ===================
const productosEl = document.getElementById("productos");
const buscarEl = document.getElementById("buscar");
const limpiarBusquedaBtn = document.getElementById("limpiar-busqueda");
const listaCarritoEl = document.getElementById("lista-carrito");
const subtotalEl = document.getElementById("subtotal");
const igvEl = document.getElementById("igv");
const totalEl = document.getElementById("total");
const limpiarCarritoBtn = document.getElementById("limpiar-carrito");
const cobrarBtn = document.getElementById("cobrar");
const clienteInput = document.getElementById("cliente");
const dniInput = document.getElementById("dni");
const metodoSelect = document.getElementById("metodo");
const anioSpan = document.getElementById("anio");
anioSpan.innerText = new Date().getFullYear();

// =================== FUNCIONES ===================
function calcularTotales() {
  const subtotal = carrito.reduce((s, i) => s + i.total, 0);
  const igv = subtotal * 0.18;
  const total = subtotal + igv;
  return { subtotal, igv, total };
}

function renderProductos(lista = productosData) {
  productosEl.innerHTML = "";
  lista.forEach(p => {
    const card = document.createElement("article");
    card.className = "card";
    card.innerHTML = `
      <div class="imgwrap"><img src="${p.img}" alt="${p.nombre}" loading="lazy"></div>
      <h3>${p.nombre}</h3>
      <div class="price">S/ ${p.precio.toFixed(2)}</div>
      <div class="stock small">Stock: <span data-stock-id="${p.id}">${p.stock}</span></div>
      <div class="actions">
        <button class="btn-info" data-id="${p.id}" data-action="ver">Detalles</button>
        <button class="btn-add" data-id="${p.id}" data-action="add"${p.stock === 0 ? " disabled" : ""}>Agregar</button>
      </div>
    `;
    productosEl.appendChild(card);
  });
}

function renderStockNumbers() {
  document.querySelectorAll("[data-stock-id]").forEach(span => {
    const id = Number(span.getAttribute("data-stock-id"));
    const ref = productosData.find(p => p.id === id);
    if (ref) {
      span.innerText = ref.stock;
      const addBtn = document.querySelector(`button.btn-add[data-id="${id}"]`);
      if (addBtn) addBtn.disabled = ref.stock === 0;
    }
  });
}

function agregarAlCarrito(producto) {
  const existente = carrito.find(i => i.id === producto.id);
  if (existente) {
    if (existente.cantidad >= producto.stock) {
      alert("No hay suficiente stock.");
      return;
    }
    existente.cantidad++;
    existente.total = existente.cantidad * existente.precio;
  } else {
    carrito.push({
      id: producto.id,
      nombre: producto.nombre,
      precio: producto.precio,
      cantidad: 1,
      total: producto.precio,
      img: producto.img
    });
  }
  actualizarCarritoUI();
}

function actualizarCarritoUI() {
  listaCarritoEl.innerHTML = "";
  if (carrito.length === 0) {
    listaCarritoEl.innerHTML = `<div class="carrito-vacio">El carrito está vacío</div>`;
    actualizarTotalesUI();
    return;
  }

  carrito.forEach(item => {
    const div = document.createElement("div");
    div.className = "carrito-item";
    div.innerHTML = `
      <img src="${item.img}" alt="${item.nombre}" />
      <div class="c-item-info">
        <b>${item.nombre}</b>
        <div class="small">S/ ${item.precio.toFixed(2)} x 
          <input class="qty" data-id="${item.id}" type="number" min="1" value="${item.cantidad}" />
        </div>
      </div>
      <div class="c-item-controls">
        <div class="small">S/ <span class="item-total">${item.total.toFixed(2)}</span></div>
        <button class="btn-secondary" data-id="${item.id}" data-action="remove">Eliminar</button>
      </div>
    `;
    listaCarritoEl.appendChild(div);
  });

  // cantidad
  listaCarritoEl.querySelectorAll(".qty").forEach(input => {
    input.addEventListener("input", e => {
      const id = Number(e.target.dataset.id);
      let val = Math.max(1, Math.floor(Number(e.target.value) || 1));
      const prod = productosData.find(p => p.id === id);
      if (val > prod.stock) {
        alert(`Solo quedan ${prod.stock} unidades.`);
        val = prod.stock;
        e.target.value = val;
      }
      actualizarCantidad(id, val);
    });
  });

  // eliminar
  listaCarritoEl.querySelectorAll("button[data-action='remove']").forEach(btn => {
    btn.addEventListener("click", e => {
      const id = Number(e.target.dataset.id);
      eliminarDelCarrito(id);
    });
  });

  actualizarTotalesUI();
}

function actualizarCantidad(id, cantidad) {
  const item = carrito.find(i => i.id === id);
  if (!item) return;
  item.cantidad = cantidad;
  item.total = item.precio * cantidad;
  const itemEl = listaCarritoEl.querySelector(`.carrito-item input[data-id="${id}"]`).closest(".carrito-item");
  itemEl.querySelector(".item-total").innerText = item.total.toFixed(2);
  actualizarTotalesUI();
}

function eliminarDelCarrito(id) {
  carrito = carrito.filter(i => i.id !== id);
  actualizarCarritoUI();
}

function actualizarTotalesUI() {
  const { subtotal, igv, total } = calcularTotales();
  subtotalEl.innerText = `S/ ${subtotal.toFixed(2)}`;
  igvEl.innerText = `S/ ${igv.toFixed(2)}`;
  totalEl.innerText = `S/ ${total.toFixed(2)}`;
}

// =================== EVENTOS ===================
renderProductos();

buscarEl.addEventListener("input", e => {
  const q = e.target.value.toLowerCase().trim();
  const filtrados = productosData.filter(p => p.nombre.toLowerCase().includes(q));
  renderProductos(filtrados);
});

limpiarBusquedaBtn.addEventListener("click", () => {
  buscarEl.value = "";
  renderProductos();
});

productosEl.addEventListener("click", e => {
  const btn = e.target.closest("button");
  if (!btn) return;
  const id = Number(btn.dataset.id);
  const action = btn.dataset.action;
  const prod = productosData.find(x => x.id === id);
  if (!prod) return;

  if (action === "add") {
    agregarAlCarrito(prod);
  } else if (action === "ver") {
    alert(`${prod.nombre}\nPrecio: S/ ${prod.precio.toFixed(2)}\nStock: ${prod.stock}`);
  }
});

limpiarCarritoBtn.addEventListener("click", () => {
  if (confirm("¿Limpiar carrito?")) { carrito = []; actualizarCarritoUI(); }
});

// =================== COBRAR Y ENVIAR AL BACKEND ===================
cobrarBtn.addEventListener("click", async () => {
  const cliente = clienteInput.value.trim();
  const dni = dniInput.value.trim();
  const metodo = metodoSelect.value;

  if (!cliente) { alert("Ingresa el nombre del cliente."); return; }
  if (!dni) { alert("Ingresa el DNI o RUC."); return; }
  if (carrito.length === 0) { alert("Agrega al menos un producto."); return; }

  // validar stock
  for (const item of carrito) {
    const ref = productosData.find(p => p.id === item.id);
    if (item.cantidad > ref.stock) {
      alert(`Stock insuficiente para ${item.nombre}. Disponible: ${ref.stock}`);
      return;
    }
  }

  // actualizar stock local
  carrito.forEach(item => {
    const ref = productosData.find(p => p.id === item.id);
    ref.stock -= item.cantidad;
  });
  renderProductos();
  renderStockNumbers();

  const { total } = calcularTotales();
  const ventaData = {
    nombreCliente: cliente,
    dni,
    metodoPago: metodo,
    total: Number(total.toFixed(2)),
    detalles: carrito.map(item => ({
      producto: { id: item.id },
      cantidad: item.cantidad,
      precioUnitario: Number(item.precio.toFixed(2)),
      total: Number(item.total.toFixed(2))
    }))
  };

  console.log("Venta JSON listo:", JSON.stringify(ventaData, null, 2));

 try {
  const response = await fetch("http://localhost:8080/api/ventas", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(ventaData)
  });

  if (!response.ok) throw new Error(`HTTP ${response.status}`);

  // 👇 IMPORTANTE: Parsear solo UNA VEZ
  const data = await response.json();
  console.log("Respuesta backend:", data);

  if (data.pdfUrl) {
    const link = document.createElement("a");
    link.href = data.pdfUrl;
    link.download = `factura_${data.ventaId}.pdf`;
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
  }

} catch (error) {
  console.error("Error enviando la venta:", error);
  alert("❌ Error al registrar la venta. Revisa consola.");
}


  carrito = [];
  actualizarCarritoUI();
  clienteInput.value = "";
  dniInput.value = "";
  metodoSelect.value = "Yape";
});
