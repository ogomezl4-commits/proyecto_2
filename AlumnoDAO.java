import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AlumnoDAO {

    public void ingresarAlumno(Alumno alumno) {

        String sql = "INSERT INTO alumnos (carnet, nombres, apellidos, seccion) VALUES (?, ?, ?, ?)";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, alumno.getCarnet());
            ps.setString(2, alumno.getNombres());
            ps.setString(3, alumno.getApellidos());
            ps.setString(4, alumno.getSeccion());

            ps.executeUpdate();

            System.out.println("Alumno ingresado correctamente.");

            ps.close();
            conexion.close();

        } catch (SQLException e) {
            System.out.println("Error al ingresar alumno: " + e.getMessage());
        }
    }

    public void buscarAlumno(String dato) {

        String sql = "SELECT a.carnet, a.nombres, a.apellidos, a.seccion, " +
                     "n.nota1, n.nota2, n.nota3, n.promedio " +
                     "FROM alumnos a LEFT JOIN notas n ON a.carnet = n.carnet " +
                     "WHERE a.carnet = ? OR a.nombres LIKE ? OR a.apellidos LIKE ?";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, dato);
            ps.setString(2, "%" + dato + "%");
            ps.setString(3, "%" + dato + "%");

            ResultSet rs = ps.executeQuery();

            boolean encontrado = false;

            while (rs.next()) {
                encontrado = true;

                System.out.println("\n--- INFORMACION DEL ALUMNO ---");
                System.out.println("Carnet: " + rs.getString("carnet"));
                System.out.println("Nombres: " + rs.getString("nombres"));
                System.out.println("Apellidos: " + rs.getString("apellidos"));
                System.out.println("Seccion: " + rs.getString("seccion"));
                System.out.println("Nota 1: " + rs.getDouble("nota1"));
                System.out.println("Nota 2: " + rs.getDouble("nota2"));
                System.out.println("Nota 3: " + rs.getDouble("nota3"));
                System.out.println("Promedio: " + rs.getDouble("promedio"));
            }

            if (!encontrado) {
                System.out.println("No se encontro ningun alumno.");
            }

            rs.close();
            ps.close();
            conexion.close();

        } catch (SQLException e) {
            System.out.println("Error al buscar alumno: " + e.getMessage());
        }
    }

    public void eliminarAlumno(String carnet) {

        String sql = "DELETE FROM alumnos WHERE carnet = ?";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, carnet);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Alumno eliminado correctamente.");
            } else {
                System.out.println("No se encontro el alumno.");
            }

            ps.close();
            conexion.close();

        } catch (SQLException e) {
            System.out.println("Error al eliminar alumno: " + e.getMessage());
        }
    }

    public void actualizarAlumno(String carnet, String nombres, String apellidos, String seccion) {

        String sql = "UPDATE alumnos SET nombres = ?, apellidos = ?, seccion = ? WHERE carnet = ?";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, nombres);
            ps.setString(2, apellidos);
            ps.setString(3, seccion);
            ps.setString(4, carnet);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Datos del alumno actualizados correctamente.");
            } else {
                System.out.println("No se encontro el alumno.");
            }

            ps.close();
            conexion.close();

        } catch (SQLException e) {
            System.out.println("Error al actualizar alumno: " + e.getMessage());
        }
    }

    public void listarAlumnos(String seccion) {

        String sql = "SELECT a.carnet, a.nombres, a.apellidos, a.seccion, " +
                     "n.nota1, n.nota2, n.nota3, n.promedio " +
                     "FROM alumnos a LEFT JOIN notas n ON a.carnet = n.carnet " +
                     "WHERE a.seccion = ? ORDER BY a.apellidos";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, seccion);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- LISTA DE ALUMNOS SECCION " + seccion + " ---");

            boolean hayDatos = false;

            while (rs.next()) {
                hayDatos = true;

                System.out.println("--------------------------------");
                System.out.println("Carnet: " + rs.getString("carnet"));
                System.out.println("Nombre: " + rs.getString("nombres") + " " + rs.getString("apellidos"));
                System.out.println("Seccion: " + rs.getString("seccion"));
                System.out.println("Promedio: " + rs.getDouble("promedio"));
            }

            if (!hayDatos) {
                System.out.println("No hay alumnos en esta seccion.");
            }

            rs.close();
            ps.close();
            conexion.close();

        } catch (SQLException e) {
            System.out.println("Error al listar alumnos: " + e.getMessage());
        }
    }
}