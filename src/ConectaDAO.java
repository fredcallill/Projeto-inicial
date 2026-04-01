import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class ConectaDAO {
    
    public Connection conectaBD() throws SQLException {
        
        Connection conn = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/scriptbd?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true",
    "root",
    "frederico"
);


        
        try {
            
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/scriptbd", 
                "root", 
                "frederico"
            );
        } catch (SQLException erro) {
        JOptionPane.showMessageDialog(null, "Erro ConexaoDAO: " + erro.getMessage());
        }
        
        return conn;
    }
}
