# Práctica JDBC con Java y Maven

Aplicación de consola para gestionar alumnos y matrículas en MySQL. La práctica abre una conexión JDBC, inserta dos alumnos y vincula una matrícula al segundo mediante `LAST_INSERT_ID()`. Confirma las inserciones con `commit()` y ejecuta `rollback()` si falla una operación antes de confirmar. Después muestra el listado de alumnos y descubre las columnas de la consulta con `ResultSetMetaData`.

## Requisitos

- JDK 17 o superior
- Apache Maven 3.6.3 o superior
- MySQL 8.0.18 o superior con el cliente de línea de comandos `mysql`

## Preparar la base de datos

Desde la raíz del repositorio, ejecuta el script una vez en una instancia de desarrollo donde puedas crear el esquema `davante`.

```sh
mysql --default-character-set=utf8mb4 -u root -p -e "SOURCE sql/schema.sql"
```

Abre una sesión de MySQL con un usuario administrador. La primera sentencia devuelve la contraseña aleatoria que usará la aplicación.

```sql
CREATE USER 'DavanteUser'@'localhost' IDENTIFIED BY RANDOM PASSWORD;
GRANT SELECT, INSERT ON davante.alumnos TO 'DavanteUser'@'localhost';
GRANT INSERT ON davante.matriculas TO 'DavanteUser'@'localhost';
```

## Ejecutar la práctica

En PowerShell, introduce la contraseña generada por MySQL cuando se te solicite.

```powershell
$clave = Read-Host 'Contraseña de DavanteUser' -AsSecureString
$env:JDBC_PASSWORD = [System.Net.NetworkCredential]::new('', $clave).Password
mvn compile exec:java
```

En Bash, ejecuta lo siguiente.

```bash
read -rs -p 'Contraseña de DavanteUser: ' JDBC_PASSWORD
printf '\n'
export JDBC_PASSWORD
mvn compile exec:java
```

| Variable de entorno | Configuración |
| --- | --- |
| `JDBC_URL` | Por defecto, `jdbc:mysql://localhost:3306/davante`. |
| `JDBC_USER` | Por defecto, `DavanteUser`. |
| `JDBC_PASSWORD` | Contraseña de MySQL. Obligatoria. |

La primera ejecución sobre el esquema recién creado debe listar cinco alumnos y mostrar que el alumno con ID 5 se ha matriculado. Cada ejecución correcta añade dos alumnos de ejemplo y una matrícula más.

## Archivos

- `src/main/java/JDBC_Maven.java` contiene el código de la entrega final, adaptado para leer la configuración de MySQL del entorno y usar correos ficticios.
- `sql/schema.sql` crea el esquema, las tablas y los datos iniciales.
- `pom.xml` configura la compilación y mantiene MySQL Connector/J 9.5.0, la versión de la entrega.
