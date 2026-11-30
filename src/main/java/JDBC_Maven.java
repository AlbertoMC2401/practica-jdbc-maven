import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBC_Maven {

   public static void main(String[] args) {

       // URL de conexión JDBC
       String url = System.getenv().getOrDefault("JDBC_URL", "jdbc:mysql://localhost:3306/davante");

       // Credenciales de acceso
       String usuario = System.getenv().getOrDefault("JDBC_USER", "DavanteUser");
       String password = System.getenv("JDBC_PASSWORD");
       if (password == null || password.isBlank()) {
           throw new IllegalStateException("Define JDBC_PASSWORD antes de ejecutar el programa.");
       }

       Connection conexion = null;
       Statement st = null;
       ResultSet rs = null;

       try {
           // Establece la conexión con la base de datos
           conexion = DriverManager.getConnection(url, usuario, password);

           // Inicia la transacción: nada se guarda hasta el commit
           conexion.setAutoCommit(false);

           st = conexion.createStatement();
           System.out.println("Conexión realizada");

           // Inserta una fila propia en alumnos
           st.executeUpdate("INSERT INTO alumnos (nombre, edad, email) "
                   + "VALUES ('Alberto', 25, 'alberto@example.com')");

           // Inserta un nuevo alumno
           st.executeUpdate("INSERT INTO alumnos(nombre, edad, email) "
                   + "VALUES ('Ana García', 20, 'ana.garcia@example.com')");

           // Obtiene el último id generado
           rs = st.executeQuery("SELECT LAST_INSERT_ID()");
           rs.next();
           int idAlumno = rs.getInt(1);

           // Inserta una matrícula asociada al alumno creado
           st.executeUpdate("INSERT INTO matriculas(curso, idAlumno) "
                   + "VALUES ('Bases de Datos', " + idAlumno + ")");

           // Si todo ha ido bien, confirma la transacción
           conexion.commit();
           System.out.println("Alumno con id " + idAlumno + " matriculado correctamente.");

           // Lee la tabla completa sin conocer sus columnas
           rs = st.executeQuery("SELECT * FROM alumnos");

           if (rs.next()) {
               ResultSetMetaData meta = rs.getMetaData();
               int numColumnas = meta.getColumnCount();

               System.out.println("Listado de alumnos:");

               // Bucle externo: recorre las filas
               do {
                   System.out.println("------------------------------------");

                   // Bucle interno: recorre las columnas de la fila actual
                   for (int i = 1; i <= numColumnas; i++) {
                       System.out.println(" " + meta.getColumnName(i) + ": " + rs.getObject(i));
                   }

                   System.out.println("------------------------------------");
               } while (rs.next());

           } else {
               System.out.println("La consulta no ha devuelto registros.");
           }

       } catch (SQLException e) {
           try {
               // Deshace todo lo hecho desde el inicio de la transacción
               if (conexion != null) {
                   conexion.rollback();
               }
               System.out.println("Error. Operación cancelada: " + e.getMessage());
           } catch (SQLException d) {
               System.out.println("Error. No se pudo realizar RollBack: " + d.getMessage());
           }
       } finally {
           // Cierre de los objetos
           try {
               if (rs != null) { rs.close(); }
               if (st != null) { st.close(); }
               if (conexion != null) { conexion.close(); }
           } catch (SQLException f) {
               System.out.println("Error. No se pudo cerrar la conexion con la base de datos: "
                       + f.getMessage());
           }
       }
   }
}
