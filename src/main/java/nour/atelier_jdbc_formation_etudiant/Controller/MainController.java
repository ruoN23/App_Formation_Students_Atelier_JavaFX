package nour.atelier_jdbc_formation_etudiant.Controller;

import nour.atelier_jdbc_formation_etudiant.DAO.FormationImp;
import nour.atelier_jdbc_formation_etudiant.DAO.StudentImp;
import nour.atelier_jdbc_formation_etudiant.Modele.Formation;
import nour.atelier_jdbc_formation_etudiant.Modele.Student;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class MainController {

    @FXML
    private ComboBox<Formation> cbFormations;

    @FXML
    private TableView<Student> tvStudents;

    @FXML
    private TableColumn<Student, String> colId;

    @FXML
    private TableColumn<Student, String> colName;

    @FXML
    private TableColumn<Student, Float> colMoyenne;

    @FXML
    private Label lblMoyenneFormation;

    private FormationImp formationDAO = new FormationImp();
    private StudentImp studentDAO = new StudentImp();

    @FXML
    public void initialize() {
        // Config TableView
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colMoyenne.setCellValueFactory(new PropertyValueFactory<>("moyenne"));

        try {
            List<Formation> formations = formationDAO.findAll();
            cbFormations.setItems(FXCollections.observableArrayList(formations));
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible de charger les formations");
        }

        // Action sur ComboBox
        cbFormations.setOnAction(event -> loadStudents());
    }

    private void loadStudents() {
        Formation selected = cbFormations.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        try {
            List<Student> students = studentDAO.getByFormation(selected.getId());
            ObservableList<Student> data = FXCollections.observableArrayList(students);
            tvStudents.setItems(data);

            // Calcul moyenne formation
            double moyenne = calculerMoyenneFormation(students);
            lblMoyenneFormation.setText(String.format("%.2f", moyenne));

        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible de charger les étudiants");
        }
    }

    @FXML
    private void onAddStudent() {
        // Ouvre le formulaire d'ajout
        AddStudentController.showDialog(cbFormations.getSelectionModel().getSelectedItem(), studentDAO, this::loadStudents);
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private double calculerMoyenneFormation(List<Student> students) {
        if (students == null || students.isEmpty()) {
            return 0.0;
        }

        double somme = 0;
        int nombreValide = 0;

        for (Student student : students) {
            if (student != null) {
                somme += student.getMoyenne();
                nombreValide++;
            }
        }

        return nombreValide > 0 ? somme / nombreValide : 0.0;
    }
}
