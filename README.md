# 🏨 ReservaHotelFX

Aplicación de escritorio desarrollada con **JavaFX** que calcula en tiempo real el presupuesto de una reserva de hotel. El usuario elige el tipo de habitación, el número de noches, los servicios adicionales y un descuento, y el resumen económico se actualiza al instante, sin pulsar ningún botón.

![Java](https://img.shields.io/badge/Java-11%2B-orange?logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/JavaFX-FXML%20%2B%20CSS-blue)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36?logo=apachemaven&logoColor=white)

---

## 📋 Índice

- [Características](#-características)
- [Tarifas y reglas de cálculo](#-tarifas-y-reglas-de-cálculo)
- [Tecnologías](#-tecnologías)
- [Requisitos](#-requisitos)
- [Instalación y ejecución](#-instalación-y-ejecución)
- [Estructura del proyecto](#-estructura-del-proyecto)
- [Arquitectura](#-arquitectura)
- [Cómo se conecta la interfaz con el código](#-cómo-se-conecta-la-interfaz-con-el-código)
- [Personalización del estilo](#-personalización-del-estilo)
- [Cómo modificar tarifas y límites](#-cómo-modificar-tarifas-y-límites)
- [Notas técnicas](#-notas-técnicas)
- [Posibles mejoras](#-posibles-mejoras)

---

## ✨ Características

- **Cálculo automático:** el presupuesto se recalcula cada vez que cambia cualquier dato (habitación, noches, servicios o descuento). No existe botón "Calcular".
- **Tipo de habitación** seleccionable desde un desplegable: Individual, Doble o Suite.
- **Número de noches** con un selector numérico (de 1 a 30).
- **Servicios adicionales:** desayuno y aparcamiento, ambos con precio por noche.
- **Descuento** de 0 % a 20 % mediante un control deslizante que se ajusta a valores enteros. El porcentaje elegido se muestra junto al slider.
- **Resumen económico** con subtotal, descuento aplicado y total, con formato español (`1.234,50 €`).
- **Botón "Limpiar"** que devuelve todos los controles a su estado inicial.
- **Menú "Cambiar estilo"** para personalizar en ejecución:
  - la **tipografía**, eligiendo entre todas las fuentes instaladas en el sistema;
  - el **color de los textos**, con un selector de color.
- **Validación de datos** en la capa de lógica, con avisos al usuario mediante ventanas emergentes.
- **Diseño visual con hoja de estilos CSS** propia (`estilos.css`).

---

## 💶 Tarifas y reglas de cálculo

### Habitaciones (precio por noche)

| Tipo       | Precio    |
|------------|-----------|
| Individual | 50,00 €   |
| Doble      | 75,00 €   |
| Suite      | 120,00 €  |

### Servicios adicionales (precio por noche)

| Servicio     | Precio   |
|--------------|----------|
| Desayuno     | 15,00 €  |
| Aparcamiento | 10,00 €  |

### Fórmula

```
precio por noche = precio de la habitación + servicios marcados
subtotal         = precio por noche × número de noches
descuento        = subtotal × porcentaje de descuento / 100
total            = subtotal − descuento
```

Todos los importes se redondean a 2 decimales.

### Ejemplo

Habitación **Doble**, **3 noches**, con **desayuno** y **aparcamiento**, y un **10 %** de descuento:

| Concepto                          | Valor    |
|-----------------------------------|----------|
| Precio por noche (75 + 15 + 10)   | 100,00 € |
| Subtotal (100 × 3)                | 300,00 € |
| Descuento (10 %)                  | 30,00 €  |
| **Total**                         | **270,00 €** |

### Límites

- Noches: mínimo 1, máximo 30.
- Descuento: entre 0 % y 20 %.

---

## 🛠 Tecnologías

| Tecnología          | Uso                                                            |
|---------------------|----------------------------------------------------------------|
| **Java 11**         | Lenguaje y nivel de compilación (`release 11`)                 |
| **JavaFX 13**       | Interfaz gráfica (`javafx-controls` y `javafx-fxml`)           |
| **FXML**            | Definición del diseño de la pantalla                           |
| **CSS de JavaFX**   | Estilos visuales (propiedades con prefijo `-fx-`)              |
| **Maven**           | Gestión de dependencias y ejecución                            |
| **Módulos de Java** | `module-info.java` para declarar dependencias y accesos        |

---

## ✅ Requisitos

- **JDK 11 o superior**
- **Maven 3.6 o superior** (o un IDE con soporte Maven, como NetBeans, IntelliJ IDEA o Eclipse)

No hace falta instalar JavaFX por separado: Maven lo descarga como dependencia.

---

## 🚀 Instalación y ejecución

### Desde la terminal

1. Descarga el proyecto desde GitHub (**Code → Download ZIP**) y descomprímelo, o clónalo con Git.
2. Abre una terminal dentro de la carpeta `ReservaHotelFX` (la que contiene el archivo `pom.xml`).
3. Compila y ejecuta:

```bash
mvn clean javafx:run
```

### Desde un IDE

1. Abre el proyecto como **proyecto Maven** (en NetBeans: *File → Open Project*).
2. Espera a que se descarguen las dependencias.
3. Ejecuta la clase `com.mycompany.reservahotelfx.App`, o lanza el objetivo Maven `javafx:run`.

### Depuración

El `pom.xml` incluye configuraciones de depuración listas para usar:

```bash
mvn clean javafx:run@debug
```

Este comando arranca la aplicación esperando a que un depurador se conecte al puerto `8000`.

---

## 📁 Estructura del proyecto

```
ReservaHotelFX/
├── pom.xml
├── nbactions.xml
└── src/main/
    ├── java/
    │   ├── module-info.java
    │   └── com/mycompany/reservahotelfx/
    │       ├── App.java                      → punto de entrada
    │       ├── PrimaryController.java        → controlador de la pantalla
    │       ├── model/
    │       │   ├── TipoHabitacion.java       → tipos de habitación y precios
    │       │   └── ResumenEconomico.java     → resultado del cálculo
    │       └── service/
    │           └── CalculadoraReserva.java   → lógica de negocio
    └── resources/com/mycompany/reservahotelfx/
        ├── primary.fxml                      → diseño de la interfaz
        └── estilos.css                       → hoja de estilos
```

### Qué hace cada archivo

| Archivo                   | Responsabilidad                                                                                           |
|---------------------------|-----------------------------------------------------------------------------------------------------------|
| `App.java`                | Crea la ventana, carga `primary.fxml` y la muestra.                                                       |
| `PrimaryController.java`  | Une la interfaz con la lógica: lee los controles, llama a la calculadora y escribe el resultado.          |
| `TipoHabitacion.java`     | Enumerado con el nombre y el precio por noche de cada habitación.                                         |
| `ResumenEconomico.java`   | Objeto inmutable con subtotal, descuento y total.                                                         |
| `CalculadoraReserva.java` | Valida los datos y realiza todos los cálculos. No depende de JavaFX.                                      |
| `primary.fxml`            | Define la disposición de todos los controles.                                                             |
| `estilos.css`             | Colores, tipografías, bordes y aspecto de los controles.                                                  |
| `module-info.java`        | Declara los módulos JavaFX necesarios y abre el paquete al `FXMLLoader`.                                  |

---

## 🧱 Arquitectura

El proyecto separa tres responsabilidades para que la interfaz no se mezcle con los cálculos:

```
┌────────────────────┐      ┌─────────────────────┐      ┌──────────────────────┐
│  Vista             │      │  Controlador        │      │  Lógica (service)    │
│  primary.fxml      │◄────►│  PrimaryController  │─────►│  CalculadoraReserva  │
│  estilos.css       │      │                     │◄─────│                      │
└────────────────────┘      └─────────────────────┘      └──────────┬───────────┘
                                                                    │ usa
                                                         ┌──────────▼───────────┐
                                                         │  Modelo (model)      │
                                                         │  TipoHabitacion      │
                                                         │  ResumenEconomico    │
                                                         └──────────────────────┘
```

- **`service`** contiene la lógica. `CalculadoraReserva` recibe datos simples (tipo, noches, booleanos, porcentaje) y devuelve un `ResumenEconomico`. No importa nada de JavaFX, así que puede probarse y reutilizarse sin abrir ninguna ventana.
- **`model`** guarda los datos del negocio: las tarifas y el resultado del cálculo.
- **El controlador** solo se encarga de conectar la pantalla con la calculadora.

---

## 🔗 Cómo se conecta la interfaz con el código

La conexión se hace entre `primary.fxml` y `PrimaryController`:

1. **El FXML indica su controlador** en el elemento raíz: `fx:controller="com.mycompany.reservahotelfx.PrimaryController"`.
2. **Cada control del FXML tiene un `fx:id`** y el controlador declara un campo `@FXML` con exactamente el mismo nombre. Al cargar el FXML, JavaFX rellena esos campos con los controles reales.
3. **Las acciones de menús y botones** se enlazan desde el FXML con `onAction="#nombreMetodo"`.
4. **`initialize()`** se ejecuta automáticamente tras la carga y deja la pantalla preparada.

### Controles inyectados (`fx:id`)

| `fx:id`           | Tipo       | Función                                                     |
|-------------------|------------|-------------------------------------------------------------|
| `raiz`            | `VBox`     | Contenedor raíz; sobre él se aplica el estilo elegido       |
| `cmbHabitacion`   | `ComboBox` | Tipo de habitación                                          |
| `spnNoches`       | `Spinner`  | Número de noches                                            |
| `chkDesayuno`     | `CheckBox` | Servicio de desayuno                                        |
| `chkAparcamiento` | `CheckBox` | Servicio de aparcamiento                                    |
| `sldDescuento`    | `Slider`   | Porcentaje de descuento                                     |
| `lblPorcentaje`   | `Label`    | Muestra el porcentaje elegido                               |
| `lblSubtotal`     | `Label`    | Importe del subtotal                                        |
| `lblDescuento`    | `Label`    | Importe del descuento                                       |
| `lblTotal`        | `Label`    | Importe total                                               |

### Acciones enlazadas desde el FXML

| Elemento                                  | Método del controlador  |
|-------------------------------------------|-------------------------|
| Botón **Limpiar**                         | `limpiar()`             |
| Menú **Cambiar tipografía...**            | `cambiarTipografia()`   |
| Menú **Cambiar color de los textos...**   | `cambiarColorTexto()`   |

### Flujo de un cambio

```
El usuario modifica un control (combo, spinner, checkbox o slider)
   → se dispara el listener registrado en initialize()
   → se ejecuta calcular()
   → se leen los valores de los controles
   → CalculadoraReserva.calcular(...) devuelve un ResumenEconomico
   → mostrarResumen() actualiza lblSubtotal, lblDescuento y lblTotal
```

Además, el texto de `lblPorcentaje` está enlazado (*binding*) al valor del slider, por lo que siempre muestra el porcentaje actual sin código adicional.

---

## 🎨 Personalización del estilo

La aplicación tiene una hoja de estilos (`estilos.css`) que define el aspecto por defecto. Los colores de texto están declarados como **variables CSS**:

| Variable             | Se usa en                          | Valor por defecto |
|----------------------|------------------------------------|-------------------|
| `-color-texto`       | Etiquetas y textos generales       | `#334155`         |
| `-color-titulo`      | Títulos de sección                 | `#0f172a`         |
| `-color-porcentaje`  | Porcentaje del descuento           | `#2563eb`         |
| `-color-total`       | Importe total                      | `#15803d`         |

Desde el menú **Cambiar estilo** el usuario puede cambiar en tiempo de ejecución:

- **Tipografía:** se abre un diálogo con todas las familias de fuentes instaladas en el sistema.
- **Color de los textos:** se abre un selector de color. El color elegido sustituye a las cuatro variables anteriores.

Ambos cambios se aplican con un estilo en línea sobre el nodo raíz (`raiz.setStyle(...)`), que tiene prioridad sobre `estilos.css` y se hereda en toda la interfaz. El color del texto del botón "Limpiar" no se modifica, porque tiene su propio color definido en la hoja de estilos.

---

## 🔧 Cómo modificar tarifas y límites

| Quieres cambiar...                  | Dónde                                                                     |
|-------------------------------------|---------------------------------------------------------------------------|
| Precio de una habitación            | `TipoHabitacion.java`, constantes del enumerado                           |
| Añadir un tipo de habitación        | `TipoHabitacion.java`: añade una constante; el combo la mostrará sola     |
| Precio del desayuno o aparcamiento  | `CalculadoraReserva.java`: `PRECIO_DESAYUNO_NOCHE`, `PRECIO_APARCAMIENTO_NOCHE` |
| Descuento máximo                    | `CalculadoraReserva.java`: `DESCUENTO_MAXIMO` y `max` del slider en `primary.fxml` |
| Máximo de noches                    | `PrimaryController.java`: constante `MAX_NOCHES`                          |
| Colores y aspecto                   | `estilos.css`                                                             |

> Los textos de los checkboxes ("Desayuno (15 €/noche)", "Aparcamiento (10 €/noche)") están escritos directamente en `primary.fxml`. Si cambias esos precios en la calculadora, actualiza también esos textos.

---

## 📝 Notas técnicas

- **Validación:** `CalculadoraReserva` lanza una `IllegalArgumentException` si recibe una habitación nula, menos de 1 noche o un descuento fuera de rango. El controlador la captura y muestra una ventana de aviso. Con los controles actuales estos casos no deberían darse desde la interfaz; la validación actúa como protección de la lógica.
- **Formato de importes:** se usa el `Locale` `es-ES`, con coma decimal y punto como separador de miles.
- **Versiones de JavaFX:** el `pom.xml` declara JavaFX 13, mientras que la cabecera de `primary.fxml` hace referencia a la versión 21 de la API. Normalmente solo genera un aviso en consola. Si quieres alinearlas, sube la versión de las dependencias en el `pom.xml` (JavaFX 21 requiere JDK 17 o superior).
- **Módulos:** `module-info.java` hace `opens` del paquete principal a `javafx.fxml`. Esto es necesario para que `FXMLLoader` pueda crear el controlador e inyectar sus campos privados. Si mueves el controlador a otro paquete, ábrelo también y actualiza `fx:controller` en el FXML.

---

## 🚧 Posibles mejoras

- Añadir **pruebas unitarias con JUnit** para `CalculadoraReserva`.
- Permitir **guardar y consultar reservas**.
- Añadir **fechas de entrada y salida** en lugar del número de noches.
- Añadir **más servicios adicionales** (spa, traslado, media pensión...).
- Soporte para **varios idiomas**.
