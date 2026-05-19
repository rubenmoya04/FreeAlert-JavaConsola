# FreeAlert

**FreeAlert** es una aplicación de consola hecha en Java que uso como radar para encontrar juegos
gratuitos. Consume la API pública de [GamerPower](https://www.gamerpower.com/api/giveaways) y deja
buscar, filtrar y ordenar todos los giveaways activos sin salir de la terminal.

---

## Funcionalidades

- Listado completo de todos los juegos y giveaways gratuitos disponibles ahora mismo.
- Búsqueda por nombre (subcadena, no distingue mayúsculas).
- Filtro por plataforma: **PC**, **PlayStation**, **Xbox**, **Android** y **Nintendo Switch**.
- Filtro por tipo: **Game**, **Loot** y **Beta**.
- Vista de detalle con valor, plataformas, fecha de fin, descripción y enlace directo al giveaway.
- Ranking *Top 5* de los giveaways más valiosos.
- Manejo de entradas inválidas sin romper el programa.

---

## Stack

- **Java 17** (compatible desde Java 11 por el uso de `java.net.http.HttpClient`).
- **`org.json`** para parsear la respuesta de la API.
- API pública de [GamerPower](https://www.gamerpower.com/api/giveaways) (sin API key).

---

## Cómo ejecutarlo

### Con IntelliJ / Eclipse / VS Code

1. Clona el repositorio:
   ```bash
   git clone https://github.com/rubenmoya04/FreeAlert-JavaConsola.git
   ```
2. Abre el proyecto en tu IDE.
3. Añade la librería `org.json` a las dependencias (en IntelliJ: *File → Project Structure → Libraries → +
   From Maven →* `org.json:json:20240303`).
4. Dale a **RUN** sobre `FreeAlert.java`.

### Por línea de comandos

```bash
cd FreeAlert
# Descarga el jar de org.json (una sola vez)
curl -LO https://repo1.maven.org/maven2/org/json/json/20240303/json-20240303.jar

# Compila y ejecuta
javac -cp "json-20240303.jar" FreeAlert.java
java  -cp ".:json-20240303.jar" FreeAlert
```

> En Windows usa `;` en lugar de `:` para el classpath.

---

## Vista previa

```
╔══════════════════════════════════════════════╗
║         💲🎮   FreeAlert   🎮💲              ║
║      Tu radar de juegos gratis 24/7          ║
╚══════════════════════════════════════════════╝

⌛ Conectando con la API de GamerPower...
✅ Cargados 142 juegos gratuitos.

📋 Menú principal
 1. Ver todos los juegos gratuitos
 2. Buscar por nombre
 3. Filtrar por plataforma
 4. Filtrar por tipo
 5. Ver detalles de un juego
 6. Top 5 más valiosos
 0. Salir
👉 Tu elección:
```

---

## Estructura del proyecto

```
FreeAlert-JavaConsola/
├── FreeAlert/
│   └── FreeAlert.java
├── .gitignore
└── README.md
```

---

## Notas

Proyecto personal con el que practico consumo de APIs REST, manejo de JSON y entrada/salida por
consola en Java. Cualquier sugerencia o mejora es bienvenida.
