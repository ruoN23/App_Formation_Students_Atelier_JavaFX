package nour.atelier_jdbc_formation_etudiant.Controller;

import nour.atelier_jdbc_formation_etudiant.DAO.StudentImp;
import nour.atelier_jdbc_formation_etudiant.Modele.Formation;
import nour.atelier_jdbc_formation_etudiant.Modele.Student;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.function.Consumer;

public class AddStudentController {

    @FXML
    private TextField tfId;

    @FXML
    private TextField tfName;

    @FXML
    private TextField tfMoyenne;

    private StudentImp studentDAO;
    private Consumer<Void> callback;
    private Formation formation;

    public static void showDialog(Formation formation, StudentImp studentDAO, Runnable callback) {
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(AddStudentController.class.getResource("/nour/atelier_jdbc_formation_etudiant/AddStudent.fxml"));
            javafx.scene.Parent root = loader.load();
            AddStudentController controller = loader.getController();
            controller.studentDAO = studentDAO;
            controller.formation = formation;
            controller.callback = v -> callback.run();

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Ajouter étudiant");
            stage.setScene(new javafx.scene.Scene(root));
            stage.showAndWait();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void onSave() {
        String id = tfId.getText().trim();
        String name = tfName.getText().trim();
        String moyenneStr = tfMoyenne.getText().trim();

        if (id.isEmpty() || name.isEmpty() || moyenneStr.isEmpty()) {
            showAlert("Erreur", "Tous les champs sont obligatoires");
            return;
        }

        try {
            float moyenne = Float.parseFloat(moyenneStr);
            Student s = Student.builder()
                    .id(id)
                    .name(name)
                    .moyenne(moyenne)
                    .formation_id(formation.getId())
                    .build();

            studentDAO.create(s);
            if (callback != null) callback.accept(null);

            ((Stage) tfId.getScene().getWindow()).close();
        } catch (NumberFormatException e) {
            showAlert("Erreur", "Moyenne invalide");
        } catch (Exception e) {
            showAlert("Erreur", e.getMessage());
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
