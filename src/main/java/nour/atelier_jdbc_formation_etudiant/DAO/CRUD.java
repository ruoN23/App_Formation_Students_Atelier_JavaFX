package nour.atelier_jdbc_formation_etudiant.DAO;

import java.util.List;
import java.util.Optional;

public interface CRUD<T, PK> {
    void create(T entity) throws Exception;
    Optional<T> findById(PK id) throws Exception; // <-- Optional ici
    List<T> findAll() throws Exception;
    void update(T entity) throws Exception;
    void delete(PK id) throws Exception;
}
