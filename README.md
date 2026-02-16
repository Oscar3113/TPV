# TPV Profesional - Sistema de Punto de Venta v2.1

## 🆕 NOVEDADES VERSIÓN 2.1

✅ **Eliminación de Productos** - Click derecho sobre productos para eliminarlos  
✅ **Gestión de Categorías Mejorada** - Elimina categorías con un click  
✅ **Iconos Optimizados** - Mejor renderizado de emojis  
✅ **Menú Contextual** - Click derecho para más opciones  

## 🎯 Características Principales

### Interfaz Mejorada
- Diseño moderno con FlatLaf Look and Feel
- Iconos emoji optimizados con renderizado HTML
- Colores profesionales y estilo limpio
- Responsive - funciona en cualquier resolución

### Funcionalidades Completas
✅ Sistema de Categorías con agregar/eliminar  
✅ Buscador de productos en tiempo real  
✅ Gestión completa de productos (agregar/eliminar)  
✅ Carrito de compras funcional  
✅ Control automático de stock  
✅ Cálculo de totales con IVA (21%)  
✅ Generación de facturas PDF profesionales  
✅ Historial de ventas persistente  
✅ Almacenamiento en XML  

## 🚀 Inicio Rápido

### Requisitos
- Java 17 o superior
- Maven 3.6 o superior

### Compilar y Ejecutar
```bash
cd TPV-Mejorado
mvn clean package
java -jar target/TPV-Profesional.jar
```

**O usa los scripts:**
- Windows: Doble click en `ejecutar.bat`
- Linux/Mac: `./ejecutar.sh`

## 📖 Guía de Uso

### 🛒 Trabajar con Productos

**Agregar al Carrito:**
- Click izquierdo en el producto

**Eliminar Producto:**
1. Click derecho sobre el producto
2. Selecciona "🗑️ Eliminar producto"
3. Confirma la eliminación

**Crear Producto:**
1. Click en "➕ Nuevo Producto"
2. Completa los datos
3. Elige un emoji para el icono
4. Click en "Guardar"

### 🏷️ Gestionar Categorías

**Agregar Categoría:**
1. Click en "🏷️ Categorías"
2. Escribe el nombre
3. Click en "Agregar Categoría"

**Eliminar Categoría:**
1. Click en "🏷️ Categorías"
2. Click en "🗑️ Eliminar" junto a la categoría
3. Confirma la eliminación
4. *Nota: Los productos de esa categoría NO se eliminan*

### 💰 Realizar Ventas

1. Agrega productos al carrito (click izquierdo)
2. Verifica el total en el panel derecho
3. Click en "💰 Cobrar"
4. Se genera automáticamente la factura PDF
5. El stock se actualiza automáticamente

### 🔍 Buscar Productos

- Escribe en el cuadro de búsqueda
- Los productos se filtran en tiempo real
- Combina con filtros de categoría

## 🎮 Controles

| Acción | Control |
|--------|---------|
| Agregar al carrito | Click izquierdo en producto |
| Eliminar producto | Click derecho → Eliminar |
| Buscar | Escribir en campo de búsqueda |
| Cancelar diálogo | Tecla ESC |

## 💾 Archivos del Sistema

El TPV genera estos archivos automáticamente:

- **categorias.xml** - Categorías del sistema
- **productos.xml** - Inventario completo
- **ventas.xml** - Historial de ventas
- **Factura_[ID].pdf** - Facturas generadas

## 🎨 Personalización

### Cambiar Iconos de Productos

Al crear un producto, puedes usar cualquier emoji:

**Bebidas:** 🥤 🍷 🍺 🧃 ☕ 🧋  
**Comida:** 🍕 🍔 🌮 🍝 🍜 🥗  
**Snacks:** 🍟 🍿 🥨 🧀 🍫 🍪  
**Postres:** 🍰 🍦 🧁 🍩 🎂 🍮  
**Otros:** 🎁 📱 💊 🔧 📚 🎮  

## 🐛 Solución de Problemas

### Los emojis se ven cortados
✅ **SOLUCIONADO** en v2.1 con renderizado HTML mejorado

### No puedo eliminar productos
- Asegúrate de hacer **click derecho** (no izquierdo)
- Debe aparecer un menú contextual
- Confirma la eliminación en el diálogo

### Error al compilar
```bash
# Verifica la versión de Java
java -version  # Debe ser 17 o superior

# Limpia y recompila
mvn clean package
```

### Los productos desaparecen al reiniciar
- Verifica que el archivo `productos.xml` exista
- Comprueba permisos de escritura en el directorio
- Los productos se guardan automáticamente al agregarlos

## 📊 Estructura del Proyecto

```
TPV-Mejorado/
├── src/main/java/com/tpv/
│   ├── Main.java                    # Clase principal
│   ├── model/                       # Modelos de datos
│   │   ├── Producto.java
│   │   ├── Categoria.java
│   │   ├── ItemCarrito.java
│   │   └── Venta.java
│   ├── ui/                          # Interfaz mejorada
│   │   └── TPVPanel.java
│   ├── components/                  # Componentes visuales
│   │   └── ProductoPanel.java
│   └── util/                        # Utilidades
│       ├── DataManager.java
│       └── PDFGenerator.java
├── pom.xml                          # Configuración Maven
├── README.md                        # Este archivo
├── ejecutar.bat                     # Script Windows
└── ejecutar.sh                      # Script Linux/Mac
```

## 🔧 Dependencias

- **FlatLaf 3.2.5** - Look and Feel moderno
- **iText html2pdf 4.0.5** - Generación de PDFs
- **Jackson XML 2.15.2** - Procesamiento de XML

## 📝 Changelog

### v2.1 (Actual)
- ✅ Agregada eliminación de productos con click derecho
- ✅ Agregada eliminación de categorías
- ✅ Mejorado renderizado de iconos emoji
- ✅ Agregado menú contextual
- ✅ Optimizado tamaño de tarjetas de producto

### v2.0
- ✅ Interfaz completamente rediseñada
- ✅ Sistema de categorías
- ✅ Buscador de productos
- ✅ Generación de PDFs
- ✅ Almacenamiento XML

## 👨‍💻 Desarrollo

Para contribuir al proyecto:

1. Clona el repositorio
2. Crea una rama para tu feature
3. Realiza tus cambios
4. Compila y prueba: `mvn clean package`
5. Crea un Pull Request

## 📄 Licencia

Este proyecto es de código abierto bajo licencia MIT.

## 🙏 Agradecimientos

Desarrollado con Java y las siguientes tecnologías:
- Swing para la interfaz gráfica
- FlatLaf para el diseño moderno
- iText para la generación de PDFs
- Maven para la gestión de dependencias

---

**TPV Profesional v2.1** - Sistema completo de Punto de Venta  
💻 Funciona en Windows, Linux y macOS  
📧 Soporte: Consulta la documentación o abre un issue
