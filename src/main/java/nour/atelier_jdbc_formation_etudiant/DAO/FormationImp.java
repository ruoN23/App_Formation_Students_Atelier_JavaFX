package nour.atelier_jdbc_formation_etudiant.DAO;

import nour.atelier_jdbc_formation_etudiant.Modele.Formation;
import nour.atelier_jdbc_formation_etudiant.Util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FormationImp implements CRUD<Formation, String> {

    @Override
    public void create(Formation f) throws Exception {
        Connection c = DBConnection.getInstance().getConnection();
        PreparedStatement ps = c.prepareStatement(
                "INSERT INTO Formation(id, name) VALUES (?, ?)"
        );
        ps.setString(1, f.getId());
        ps.setString(2, f.getName());
        ps.executeUpdate();
    }

    @Override
    public Optional<Formation> findById(String id) throws Exception {
        Connection c = DBConnection.getInstance().getConnection();
        PreparedStatement ps = c.prepareStatement(
                "SELECT * FROM Formation WHERE id = ?"
        );
        ps.setString(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return Optional.of(Formation.builder()
                    .id(rs.getString("id"))
                    .name(rs.getString("name"))
                    .build()
            );
        }
        return Optional.empty();
    }

    @Override
    public List<Formation> findAll() throws Exception {
        List<Formation> list = new ArrayList<>();
        Connection c = DBConnection.getInstance().getConnection();
        ResultSet rs = c.prepareStatement("SELECT * FROM Formation").executeQuery();

        while (rs.next()) {
            list.add(Formation.builder()
                    .id(rs.getString("id"))
                    .name(rs.getString("name"))
                    .build()
            );
        }
        return list;
    }

    @Override
    public void update(Formation f) throws Exception {
        Connection c = DBConnection.getInstance().getConnection();
        PreparedStatement ps = c.prepareStatement(
                "UPDATE Formation SET name = ? WHERE id = ?"
        );
        ps.setString(1, f.getName());
        ps.setString(2, f.getId());
        ps.executeUpdate();
    }

    @Override
    public void delete(String id) throws Exception {
        Connection c = DBConnection.getInstance().getConnection();
        PreparedStatement ps = c.prepareStatement(
                "DELETE FROM Formation WHERE id = ?"
        );
        ps.setString(1, id);
        ps.executeUpdate();
    }
}
