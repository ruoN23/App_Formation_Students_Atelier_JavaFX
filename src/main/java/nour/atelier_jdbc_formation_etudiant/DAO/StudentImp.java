package nour.atelier_jdbc_formation_etudiant.DAO;

import nour.atelier_jdbc_formation_etudiant.Modele.Student;
import nour.atelier_jdbc_formation_etudiant.Util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentImp implements CRUD<Student, String> {

    private void validate(Student s) throws Exception {
        if (s.getMoyenne() == null || s.getMoyenne() < 0 || s.getMoyenne() > 20) {
            throw new Exception("La moyenne doit être comprise entre 0 et 20.");
        }
    }

    @Override
    public void create(Student s) throws Exception {
        validate(s);

        Connection c = DBConnection.getInstance().getConnection();
        PreparedStatement ps = c.prepareStatement(
                "INSERT INTO Student(id, name, moyenne, formation_id) VALUES (?, ?, ?, ?)"
        );
        ps.setString(1, s.getId());
        ps.setString(2, s.getName());
        ps.setFloat(3, s.getMoyenne());
        ps.setString(4, s.getFormation_id());
        ps.executeUpdate();
    }

    @Override
    public Optional<Student> findById(String id) throws Exception {
        Connection c = DBConnection.getInstance().getConnection();
        PreparedStatement ps = c.prepareStatement(
                "SELECT * FROM Student WHERE id = ?"
        );
        ps.setString(1, id);

        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return Optional.of(Student.builder()
                    .id(rs.getString("id"))
                    .name(rs.getString("name"))
                    .moyenne(rs.getFloat("moyenne"))
                    .formation_id(rs.getString("formation_id"))
                    .build()
                    );
        }
        return Optional.empty();
    }

    @Override
    public List<Student> findAll() throws Exception {
        List<Student> list = new ArrayList<>();
        Connection c = DBConnection.getInstance().getConnection();
        ResultSet rs = c.prepareStatement("SELECT * FROM Student").executeQuery();

        while (rs.next()) {
            list.add(Student.builder()
                    .id(rs.getString("id"))
                    .name(rs.getString("name"))
                    .moyenne(rs.getFloat("moyenne"))
                    .formation_id(rs.getString("formation_id"))
                    .build()
            );
        }
        return list;
    }

    @Override
    public void update(Student s) throws Exception {
        validate(s);

        Connection c = DBConnection.getInstance().getConnection();
        PreparedStatement ps = c.prepareStatement(
                "UPDATE Student SET name = ?, moyenne = ?, formation_id = ? WHERE id = ?"
        );
        ps.setString(1, s.getName());
        ps.setFloat(2, s.getMoyenne());
        ps.setString(3, s.getFormation_id());
        ps.setString(4, s.getId());
        ps.executeUpdate();
    }

    @Override
    public void delete(String id) throws Exception {
        Connection c = DBConnection.getInstance().getConnection();
        PreparedStatement ps = c.prepareStatement(
                "DELETE FROM Student WHERE id = ?"
        );
        ps.setString(1, id);
        ps.executeUpdate();
    }

    // Étudiants d'une formation
    public List<Student> getByFormation(String formationId) throws Exception {
        List<Student> list = new ArrayList<>();
        Connection c = DBConnection.getInstance().getConnection();

        PreparedStatement ps = c.prepareStatement(
                "SELECT * FROM Student WHERE formation_id = ?"
        );
        ps.setString(1, formationId);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            list.add(Student.builder()
                    .id(rs.getString("id"))
                    .name(rs.getString("name"))
                    .moyenne(rs.getFloat("moyenne"))
                    .formation_id(rs.getString("formation_id"))
                    .build()
            );
        }

        return list;
    }
}
