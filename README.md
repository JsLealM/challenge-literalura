# LiterAlura 📚

**LiterAlura** es un catálogo de libros interactivo desarrollado en **Java + Spring Boot**.  
Permite explorar libros y autores consumiendo datos desde una API pública, trabajar con JSON y realizar consultas avanzadas sobre la información, todo directamente desde la consola.  
El proyecto soporta persistencia en una **base de datos relacional** (ej. PostgreSQL), configurada mediante variables de entorno en `application.properties`.

---

## 🎯 Objetivo

Desarrollar un Catálogo de Libros que:

- Permita buscar libros y autores a través de una API pública.
- Convierta y analice datos JSON en objetos Java.
- Ofrezca la posibilidad de filtrar autores vivos en un año específico.
- Inserte y consulte información en la base de datos.
- Brinde interacción en consola con distintas opciones.

---

## 🛠️ Tecnologías utilizadas

- **Java 17+**
- **Spring Boot**
- **JPA / Hibernate** (para gestión de entidades)
- **Jackson** (parseo de JSON)
- **PostgreSQL** (base de datos)
- **API pública de libros** (ej. [Gutendex](https://gutendex.com/))

---

## 📦 Estructura del proyecto

```
src/
 ├─ main/
 │   ├─ java/
 │   │   ├─ model/               # Entidades
 │   │   │   ├─ Autor.java
 │   │   │   ├─ Libro.java
 │   │   │   ├─ Datos.java
 │   │   │   ├─ DatosAutor.java
 │   │   │   └─ DatosLibro.java
 │   │   ├─ principal/
 │   │   │   └─ Principal.java   # Clase con menú de consola
 │   │   ├─ repository/
 │   │   │   ├─ AutorRepository.java
 │   │   │   └─ LibroRepository.java
 │   │   └─ service/
 │   │       ├─ ConsumoAPI.java
 │   │       ├─ ConvierteDatos.java
 │   │       ├─ IConvierteDatos.java
 │   │       └─ LibroService.java
 │   └─ LiteraturaApplication.java # Clase principal Spring Boot
 └─ resources/
     └─ application.properties
```

---

## ⚙️ Funcionalidades principales

- **Búsqueda de libros por título o autor** → consulta la API y muestra resultados en consola.
- **Visualización detallada de libros** → título, autor(es), idioma(s) y descargas.
- **Filtrado de autores vivos en un año específico**
  ```java
  @Query("SELECT a FROM Autor a WHERE a.fechaNacimiento <= :anho AND (a.fechaFallecimiento IS NULL OR a.fechaFallecimiento > :anho)")
  List<Autor> buscarAutoresVivos(Integer anho);
  ```  
- **Conversión de datos JSON a objetos Java** → mediante `ConvierteDatos` se mapean las respuestas de la API a `DatosLibro` y `DatosAutor`.
- **Interacción por consola** (en `Principal.java`):
    - Buscar libros
    - Listar Libros
    - Listar autores
    - Filtrar autores vivos por año
    - Listar Libros por idioma
    - Salir del programa

---

## 📝 Uso

### 1. Clonar el proyecto

```bash
git clone https://github.com/usuario/literalura.git
cd literalura
```

### 2. Configurar variables de entorno en `application.properties`

Ejemplo con PostgreSQL:

```properties
spring.application.name=literatura

spring.datasource.url=jdbc:postgresql://${DB_HOST}/${DB_NAME}
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASS}
spring.datasource.driver-class-name=org.postgresql.Driver
hibernate.dialect=org.hibernate.dialect.HSQLDialect

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.format-sql=true
```

Variables requeridas:
- `DB_HOST` → Host de la base de datos
- `DB_NAME` → Nombre de la base
- `DB_USER` → Usuario
- `DB_PASS` → Contraseña

### 3. Ejecutar la aplicación

```bash
mvn spring-boot:run
```

### 4. Interactuar con el sistema

Seguir las instrucciones del menú en consola para explorar libros y autores.

---

## 💡 Tips

- Se puede modificar la lógica de filtrado en `AutorRepository` según tus necesidades.
- `ConvierteDatos` facilita el mapeo del JSON de la API hacia tus objetos.