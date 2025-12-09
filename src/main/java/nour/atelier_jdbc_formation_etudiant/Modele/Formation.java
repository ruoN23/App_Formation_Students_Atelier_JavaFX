package nour.atelier_jdbc_formation_etudiant.Modele;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Formation {
    private String id;
    private String name;
    @Override
    public String toString() {
        return name;
    }
}
