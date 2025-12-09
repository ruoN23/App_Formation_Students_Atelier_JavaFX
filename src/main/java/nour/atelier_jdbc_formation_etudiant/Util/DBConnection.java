package nour.atelier_jdbc_formation_etudiant.Util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
//Classe Singleton
public class DBConnection {
    // Instance unique
    private static DBConnection instance;
    private Connection connection;
    private final String url = "jdbc:mysql://localhost:3306/ginf2";
    private final String user = "root";
    private final String password = "00000000";

    // Constructeur privé pour empêcher l'instanciation
    DBConnection() throws SQLException {
        try {
            // Optionnel : pas obligatoire pour les drivers modernes
            // Class.forName("com.mysql.cj.jdbc.Driver");
            this.connection = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to database.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de la connexion à la DB");
            throw e;
        }
    }

    // Méthode pour récupérer l’instance unique
    public static DBConnection getInstance() throws SQLException {
        if (instance == null) {
            instance = new DBConnection();
        }
        return instance;
    }

    // Getter pour la connection
    public Connection getConnection() {
        return connection;
    }
}
