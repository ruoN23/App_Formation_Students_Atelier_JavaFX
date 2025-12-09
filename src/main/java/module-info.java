module nour.atelier_jdbc_formation_etudiant {
    // Dépendances
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;
    requires static lombok;  // Ajoutez Lombok ici

    // Permissions pour JavaFX
    opens nour.atelier_jdbc_formation_etudiant to javafx.fxml, javafx.base;
    opens nour.atelier_jdbc_formation_etudiant.Controller to javafx.fxml, javafx.base;
    opens nour.atelier_jdbc_formation_etudiant.Modele to javafx.base, javafx.fxml;

    // Exports
    exports nour.atelier_jdbc_formation_etudiant;
    exports nour.atelier_jdbc_formation_etudiant.Modele;
    exports nour.atelier_jdbc_formation_etudiant.Controller;
}