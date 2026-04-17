import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class eliminarEmpleado {
    public static void main(String[] args) {

        String url ="jdbc:oracle:thin:@localhost:1521:xe";
        String usuario = "RIBERA";
        String contraseña = "ribera";

        try(Connection conn = DriverManager.getConnection(url, usuario, contraseña)){
            String sql = "DELETE FROM EJEMPLOCONEXION WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, 4);
            int filasEliminadas = stmt.executeUpdate();

            System.out.println("Filas eliminadas: " + filasEliminadas);

        }catch(SQLException e ){
            System.out.println("Error al conectar" + e.getMessage());
        }

    }
}