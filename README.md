# 🛒 Tienda Virtual POO

Aplicación de consola en **Java** que simula la compra en una tienda virtual de internet: identificación del cliente, búsqueda de productos por categoría, carrito de la compra y formalización del pedido con forma de envío, dirección y método de pago. Al confirmar el pedido se genera un **resumen en PDF** con la librería iText.

Práctica 2 de la asignatura **Programación Orientada a Objetos** (Grado en Ingeniería Informática en Tecnologías de la Información, Universidad Miguel Hernández, curso 2026-2027).

---

## ✨ Funcionalidades

- **Acceso a la tienda** de tres formas:
  - Usuario registrado (correo y contraseña).
  - Alta de un usuario nuevo.
  - Invitado (los datos mínimos se piden al formalizar la compra).
- **Catálogo con tres categorías**, cada una con su propio tipo de IVA:
  | Categoría | Datos propios | IVA |
  |---|---|---|
  | Alimentación | Fecha de caducidad | 4 % |
  | Libros | ISBN, título, autores, editorial | 10 % |
  | Discos | Artista o grupo, género (infantil, pop, rock, dance) | 21 % |
- **Carrito de la compra**: añadir varias unidades de cada producto, listar el contenido con los importes y vaciarlo.
- **Compra guiada en 4 pasos**, pudiendo volver al paso anterior en cualquier momento:
  1. Opción de envío (entrega hoy, 1 día, exprés o estándar).
  2. Dirección de envío (guardada o nueva).
  3. Forma de pago (PayPal o tarjeta de crédito, con validación de los datos).
  4. Resumen y confirmación.
- **Historial del usuario registrado**: se guardan sus pedidos, formas de pago y direcciones de envío para reutilizarlas.
- **Resumen del pedido en PDF**, que se guarda en la carpeta `data/`.
- **Persistencia en JSON** con Gson: los usuarios y los pedidos se guardan en `data/usuarios.json` y `data/pedidos.json` y se conservan entre ejecuciones.

## 🧱 Conceptos de POO aplicados

- **Herencia y clases abstractas**: `Cliente`, `Producto` y `MetodoPago` reúnen los datos comunes de sus subclases.
- **Polimorfismo**: cada clase sobrescribe `dameCadena()` para mostrarse a su manera, y los listados trabajan con la clase padre.
- **Interfaces**: `IMostrable` estandariza cómo se muestran los objetos por pantalla.
- **Enumerados**: `FormaEnvio`, `TipoTarjeta` y `Genero`.
- **Patrón Singleton**: `TiendaVirtual` y `GestorPersistencia` tienen una única instancia, accesible con `getInstancia()`.
- **Excepciones**: los constructores validan sus datos y los menús controlan las entradas incorrectas.

```mermaid
classDiagram
    class IMostrable {
        <<interface>>
        +dameCadena() String
    }
    class Cliente {
        <<abstract>>
    }
    class Producto {
        <<abstract>>
    }
    class MetodoPago {
        <<abstract>>
    }
    IMostrable <|.. Cliente
    IMostrable <|.. Producto
    IMostrable <|.. MetodoPago
    IMostrable <|.. Pedido
    IMostrable <|.. LineaPedido
    Cliente <|-- ClienteOcasional
    Cliente <|-- UsuarioRegistrado
    Producto <|-- Alimentacion
    Producto <|-- Libro
    Producto <|-- Disco
    MetodoPago <|-- PayPal
    MetodoPago <|-- TarjetaCredito
    Pedido "1" *-- "1..*" LineaPedido
    LineaPedido --> Producto
    Pedido --> Cliente
    Pedido --> MetodoPago
```

## 📁 Estructura del proyecto

```
TiendaVirtualPractica/
├── src/es/umh/poo/practica2/
│   ├── app/          Main y TiendaVirtual (menús y flujo de la aplicación)
│   ├── clientes/     Cliente, ClienteOcasional, UsuarioRegistrado
│   ├── interfaces/   IMostrable
│   ├── pagos/        MetodoPago, PayPal, TarjetaCredito, TipoTarjeta
│   ├── pdf/          GeneradorPDF
│   ├── persistencia/ GestorPersistencia, AdaptadorHerencia, AdaptadorLocalDate
│   ├── pedidos/      Pedido, LineaPedido, FormaEnvio
│   └── productos/    Producto, Alimentacion, Libro, Disco, Genero
├── libs/             Librerías externas (iText 5)
├── data/             Usuarios y pedidos en JSON, y los PDF de los pedidos
└── doc/              Documentación JavaDoc
```

## ⚙️ Requisitos

- **Java 17 o superior** (desarrollado con Java 25).
- **iText 5.5.13.4**, incluida en `libs/itextpdf-5.5.13.4.jar`.
- **Gson 2.15.0**, incluida en `libs/`, para guardar los datos en JSON.

## ▶️ Cómo ejecutarlo

### Desde Eclipse

1. **File → Import → General → Existing Projects into Workspace** y selecciona la carpeta del proyecto.
2. Comprueba que los `.jar` de iText y Gson de la carpeta `libs` aparecen en **Referenced Libraries**. Si no, haz clic derecho sobre cada `.jar` → **Build Path → Add to Build Path**.
3. Ejecuta `es.umh.poo.practica2.app.Main` con **Run As → Java Application**.

### Desde la terminal

Desde la carpeta del proyecto, en Linux o macOS:

```bash
javac -encoding UTF-8 -cp "libs/*" -d bin $(find src -name "*.java")
java -cp "bin:libs/*" es.umh.poo.practica2.app.Main
```

En Windows, el separador del classpath es `;` en lugar de `:`.

## 👤 Usuarios de prueba

Usuarios registrados que se crean la primera vez que se ejecuta el programa (los datos son ficticios):

| Correo | Contraseña | Formas de pago guardadas |
|---|---|---|
| `usu@realmadrid.com` | `BestTe@mOfW0rld` | Tarjeta VISA |
| `dave@megadeth.com` | `Rust1nP3ace` | PayPal |
| `pepe@mail.com` | `1234` | PayPal |
| `ana@mail.com` | `abcd` | — |
| `luis@mail.com` | `pass` | — |
| `marta@mail.com` | `qwerty` | — |

## 📄 Ejemplo de uso

```
/*********************************************/
/********** TIENDA VIRTUAL POO ***************/
/*********************************************/
-----------------------------------
    (R) Usuario registrado
    (A) Alta de usuario
    (I) Usuario invitado
    (S) Salir: Saldrá del programa
-----------------------------------
Seleccione una opción: R
Introduzca el correo: pepe@mail.com
Password: 1234
-----------------------------------
Bienvenido de nuevo: Pepe - Perez
```

Al confirmar un pedido:

```
PEDIDO REALIZADO CORRECTAMENTE, ESPERAMOS VERLE PRONTO EN NUESTRA TIENDA :)
Se ha generado el resumen del pedido en: data/pedido_1.pdf
```

El PDF se abre con un visor de PDF o con el navegador (no con el editor de texto de Eclipse).

## 📚 Documentación

La documentación JavaDoc de todas las clases está en la carpeta `doc/`. Abre `doc/index.html` en el navegador para consultarla.

## ✍️ Autor

**Sergio Ros León**, estudiante de 2º de Ingeniería Informática en Tecnologías de la Información (UMH).
