package nour.atelier_jdbc_formation_etudiant;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/nour/atelier_jdbc_formation_etudiant/Main.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setTitle("Gestion des formations et étudiants");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
