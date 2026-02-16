# GUÍA VISUAL DEL TPV PROFESIONAL

## 🖥️ Pantalla Principal

```
┌─────────────────────────────────────────────────────────────────────────┐
│  🛒 TPV PROFESIONAL        📋 Historial  ➕ Nuevo Producto  🏷️ Categorías│
├──────────────────────────────────────────┬──────────────────────────────┤
│                                          │                              │
│  Productos                               │  Carrito         [5 items]  │
│  ┌──────────────────────────────┐        │                              │
│  │  🔍 Buscar productos...      │        │  ┌─────┬──────────┬─────┐   │
│  └──────────────────────────────┘        │  │Cant.│Producto  │Total│   │
│                                          │  ├─────┼──────────┼─────┤   │
│  [Todos] [Bebidas] [Snacks] [Comida]    │  │  2  │🥤 Pepsi  │4.60€│   │
│                                          │  │  1  │🍟 Patatas│1.80€│   │
│  ┌─────┐ ┌─────┐ ┌─────┐ ┌─────┐        │  │  1  │🍫 Chocol │1.50€│   │
│  │ 🥤  │ │ 🥤  │ │ 🍊  │ │ 💧  │        │  └─────┴──────────┴─────┘   │
│  │Coca │ │Pepsi│ │Fanta│ │Agua │        │                              │
│  │2.50€│ │2.30€│ │2.20€│ │1.50€│        │  Subtotal:          7.90 €   │
│  └─────┘ └─────┘ └─────┘ └─────┘        │  IVA (21%):         1.66 €   │
│                                          │  ─────────────────────────   │
│  ┌─────┐ ┌─────┐ ┌─────┐ ┌─────┐        │  TOTAL:             9.56 €   │
│  │ 🍟  │ │ 🌮  │ │ 🍫  │ │ 🍕  │        │                              │
│  │Patat│ │Dorit│ │Choco│ │Pizza│        │  [🗑️ Limpiar] [💰 Cobrar]   │
│  │1.80€│ │2.00€│ │1.50€│ │8.50€│        │                              │
│  └─────┘ └─────┘ └─────┘ └─────┘        │                              │
│                                          │                              │
└──────────────────────────────────────────┴──────────────────────────────┘
```

## 📝 Formulario Nuevo Producto

```
┌──────────────────────────────┐
│  Nuevo Producto              │
├──────────────────────────────┤
│  Nombre:                     │
│  [_________________________] │
│                              │
│  Precio (€):                 │
│  [_________________________] │
│                              │
│  Categoría:                  │
│  [Bebidas ▼________________] │
│                              │
│  Stock:                      │
│  [100______________________] │
│                              │
│  Icono (emoji):              │
│  [📦_______________________] │
│                              │
│                  [Guardar]   │
└──────────────────────────────┘
```

## 🧾 Factura PDF Generada

```
╔═══════════════════════════════════════╗
║     🛒 TPV PROFESIONAL                ║
║     Terminal Punto de Venta           ║
║     CIF: B-12345678                   ║
╠═══════════════════════════════════════╣
║                                       ║
║  Factura Nº: 1707843200000           ║
║  Fecha: 13/02/2026 10:30:45          ║
║                                       ║
╠═══════════════════════════════════════╣
║  Cant.  Producto         P.U.  Total ║
║  ────────────────────────────────── ║
║    2    🥤 Pepsi        2.30€  4.60€ ║
║    1    🍟 Patatas      1.80€  1.80€ ║
║    1    🍫 Chocolate    1.50€  1.50€ ║
║  ────────────────────────────────── ║
║                                       ║
║              Subtotal:        7.90 € ║
║              IVA (21%):       1.66 € ║
║              ═══════════════════════ ║
║              TOTAL:           9.56 € ║
║                                       ║
╠═══════════════════════════════════════╣
║        Gracias por su compra         ║
╚═══════════════════════════════════════╝
```

## 🎨 Características Visuales

### Colores del Sistema
- **Azul Primario** (#2563EB) - Botones principales, headers
- **Verde Secundario** (#10B981) - Botón cobrar, precios
- **Rojo** (#EF4444) - Botón limpiar, alertas
- **Amarillo** (#F59E0B) - Advertencias

### Iconos Emoji Soportados
🥤 🍊 💧 🍟 🌮 🍫 🍕 🍔 🥪 🍦 🍰
🛒 💰 🗑️ 📋 ➕ 🏷️ 🔍 ✅ ⚠️

## 🖱️ Interacciones

### Click en Producto
1. Verifica stock disponible
2. Agrega al carrito o incrementa cantidad
3. Muestra notificación de confirmación
4. Actualiza totales automáticamente

### Botón Cobrar
1. Valida que el carrito no esté vacío
2. Crea registro de venta
3. Actualiza stock de productos
4. Genera factura PDF
5. Guarda en historial
6. Limpia el carrito

### Botón Limpiar
1. Pide confirmación al usuario
2. Vacía completamente el carrito
3. Resetea totales a cero

## 📊 Gestión de Stock

El sistema actualiza automáticamente el stock:

```
Estado Inicial:     Después de Venta:
┌─────────┐        ┌─────────┐
│  Pepsi  │        │  Pepsi  │
│Stock: 45│  →→→   │Stock: 43│
└─────────┘        └─────────┘
(Vendidas 2 unidades)
```

## 💡 Consejos de Uso

1. **Organiza por Categorías** - Usa las categorías para encontrar productos rápidamente
2. **Usa el Buscador** - Escribe parte del nombre para filtrar
3. **Verifica el Stock** - El sistema te avisará si no hay stock
4. **Revisa el Carrito** - Puedes ver el detalle antes de cobrar
5. **Consulta el Historial** - Todas las ventas quedan registradas
6. **Guarda las Facturas** - Los PDFs se generan automáticamente

## 🎯 Flujo de Trabajo Recomendado

```
1. INICIAR
   ↓
2. Seleccionar Categoría (opcional)
   ↓
3. Click en Productos para agregar al carrito
   ↓
4. Revisar items y totales en el carrito
   ↓
5. Click en "💰 Cobrar"
   ↓
6. Se genera factura PDF
   ↓
7. Venta completada y registrada
   ↓
8. Carrito limpio para nueva venta
```

## ⚙️ Teclas Rápidas

- **Enter** en búsqueda: Filtra productos
- **Esc** en diálogos: Cancelar
- **Tab**: Navegar entre campos

## 📱 Adaptabilidad

El TPV se adapta a diferentes resoluciones:
- Mínimo recomendado: 1200x700 píxeles
- Óptimo: 1920x1080 píxeles
- Los paneles se redimensionan automáticamente
