import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class NotaDAO {

    public void ingresarNota(Nota nota) {

        String sql = "INSERT INTO notas (carnet, nota1, nota2, nota3, promedio) VALUES (?, ?, ?, ?, ?)";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, nota.getCarnet());
            ps.setDouble(2, nota.getNota1());
            ps.setDouble(3, nota.getNota2());
            ps.setDouble(4, nota.getNota3());
            ps.setDouble(5, nota.getPromedio());

            ps.executeUpdate();

            System.out.println("Notas ingresadas correctamente.");

            ps.close();
            conexion.close();

        } catch (SQLException e) {
            System.out.println("Error al ingresar notas: " + e.getMessage());
        }
    }

    public void actualizarNotas(String carnet, double nota1, double nota2, double nota3) {

        double promedio = (nota1 + nota2 + nota3) / 3;

        String sql = "UPDATE notas SET nota1 = ?, nota2 = ?, nota3 = ?, promedio = ? WHERE carnet = ?";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setDouble(1, nota1);
            ps.setDouble(2, nota2);
            ps.setDouble(3, nota3);
            ps.setDouble(4, promedio);
            ps.setString(5, carnet);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Notas actualizadas correctamente.");
            } else {
                System.out.println("No se encontraron notas para ese alumno.");
            }

            ps.close();
            conexion.close();

        } catch (SQLException e) {
            System.out.println("Error al actualizar notas: " + e.getMessage());
        }
    }

    public void obtenerPromedios() {

        String sql = "SELECT a.seccion, AVG(n.promedio) AS promedio_seccion " +
                     "FROM alumnos a INNER JOIN notas n ON a.carnet = n.carnet " +
                     "GROUP BY a.seccion";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- PROMEDIOS POR SECCION ---");

            boolean hayDatos = false;

            while (rs.next()) {
                hayDatos = true;

                System.out.println("Seccion: " + rs.getString("seccion"));
                System.out.println("Promedio: " + rs.getDouble("promedio_seccion"));
                System.out.println("--------------------------------");
            }

            if (!hayDatos) {
                System.out.println("No hay notas registradas.");
            }

            rs.close();
            ps.close();
            conexion.close();

        } catch (SQLException e) {
            System.out.println("Error al obtener promedios: " + e.getMessage());
        }
    }
}