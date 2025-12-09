CREATE TABLE Formation (
                           id VARCHAR(50) PRIMARY KEY,
                           name VARCHAR(100)
);

CREATE TABLE Student (
                         id VARCHAR(50) PRIMARY KEY,
                         name VARCHAR(100),
                         moyenne FLOAT,
                         formation_id VARCHAR(50),
                         FOREIGN KEY (formation_id) REFERENCES Formation(id)
);

-- Insertion des formations
INSERT INTO Formation (id, name) VALUES
                                     ('F001', 'Informatique'),
                                     ('F002', 'Mathématiques'),
                                     ('F003', 'Physique'),
                                     ('F004', 'Chimie'),
                                     ('F005', 'Biologie'),
                                     ('F006', 'Économie'),
                                     ('F007', 'Droit'),
                                     ('F008', 'Langues'),
                                     ('F009', 'Histoire'),
                                     ('F010', 'Génie Civil');

-- Insertion des étudiants pour la formation Informatique
INSERT INTO Student (id, name, moyenne, formation_id) VALUES
                                                          ('S001', 'Jean Dupont', 15.5, 'F001'),
                                                          ('S002', 'Marie Curie', 18.2, 'F001'),
                                                          ('S003', 'Pierre Martin', 12.0, 'F001'),
                                                          ('S004', 'Sophie Bernard', 16.8, 'F001'),
                                                          ('S005', 'Thomas Leroy', 14.3, 'F001'),
                                                          ('S006', 'Laura Petit', 17.5, 'F001'),
                                                          ('S007', 'Nicolas Blanc', 11.2, 'F001'),
                                                          ('S008', 'Emma Dubois', 19.0, 'F001');

-- Insertion des étudiants pour la formation Mathématiques
INSERT INTO Student (id, name, moyenne, formation_id) VALUES
                                                          ('S009', 'Alexandre Moreau', 16.0, 'F002'),
                                                          ('S010', 'Camille Lefebvre', 14.7, 'F002'),
                                                          ('S011', 'Antoine Simon', 13.5, 'F002'),
                                                          ('S012', 'Julie Laurent', 17.8, 'F002'),
                                                          ('S013', 'Maxime Michel', 15.2, 'F002'),
                                                          ('S014', 'Chloé Garcia', 12.9, 'F002');

-- Insertion des étudiants pour la formation Physique
INSERT INTO Student (id, name, moyenne, formation_id) VALUES
                                                          ('S015', 'Lucas David', 18.5, 'F003'),
                                                          ('S016', 'Sarah Robert', 16.3, 'F003'),
                                                          ('S017', 'Paul Richard', 14.8, 'F003'),
                                                          ('S018', 'Manon Durand', 13.2, 'F003'),
                                                          ('S019', 'Hugo Vincent', 17.0, 'F003');

-- Insertion des étudiants pour la formation Chimie
INSERT INTO Student (id, name, moyenne, formation_id) VALUES
                                                          ('S020', 'Inès Morel', 15.7, 'F004'),
                                                          ('S021', 'Benjamin Girard', 12.5, 'F004'),
                                                          ('S022', 'Zoé Fournier', 18.9, 'F004'),
                                                          ('S023', 'Louis Roux', 14.1, 'F004');

-- Insertion des étudiants pour la formation Biologie
INSERT INTO Student (id, name, moyenne, formation_id) VALUES
                                                          ('S024', 'Léa Fontaine', 16.5, 'F005'),
                                                          ('S025', 'Jules Mercier', 13.8, 'F005'),
                                                          ('S026', 'Clara Dupuy', 15.9, 'F005'),
                                                          ('S027', 'Mathieu Lambert', 17.2, 'F005'),
                                                          ('S028', 'Anna Boucher', 12.7, 'F005');

-- Insertion des étudiants pour la formation Économie
INSERT INTO Student (id, name, moyenne, formation_id) VALUES
                                                          ('S029', 'Romain Rousseau', 14.5, 'F006'),
                                                          ('S030', 'Alice Leclerc', 16.8, 'F006'),
                                                          ('S031', 'Victor Schmitt', 13.2, 'F006'),
                                                          ('S032', 'Émilie Henry', 18.1, 'F006');

-- Insertion des étudiants pour la formation Droit
INSERT INTO Student (id, name, moyenne, formation_id) VALUES
                                                          ('S033', 'Arthur Perrin', 15.0, 'F007'),
                                                          ('S034', 'Juliette Faure', 17.5, 'F007'),
                                                          ('S035', 'Guillaume Marchand', 14.3, 'F007'),
                                                          ('S036', 'Charlotte Denizot', 16.2, 'F007'),
                                                          ('S037', 'Samuel Dumas', 13.9, 'F007');

-- Insertion des étudiants pour la formation Langues
INSERT INTO Student (id, name, moyenne, formation_id) VALUES
                                                          ('S038', 'Margot Lucas', 16.7, 'F008'),
                                                          ('S039', 'Baptiste Brun', 12.8, 'F008'),
                                                          ('S040', 'Lisa Marie', 18.3, 'F008'),
                                                          ('S041', 'Sébastien Barbier', 14.6, 'F008');

-- Insertion des étudiants pour la formation Histoire
INSERT INTO Student (id, name, moyenne, formation_id) VALUES
                                                          ('S042', 'Célia Arnaud', 15.8, 'F009'),
                                                          ('S043', 'Gabriel Philippe', 13.5, 'F009'),
                                                          ('S044', 'Eva Lemoine', 17.1, 'F009'),
                                                          ('S045', 'Nathan Roy', 12.4, 'F009');

-- Insertion des étudiants pour la formation Génie Civil
INSERT INTO Student (id, name, moyenne, formation_id) VALUES
                                                          ('S046', 'Maëlys Le Gall', 16.4, 'F010'),
                                                          ('S047', 'Théo Guerin', 14.9, 'F010'),
                                                          ('S048', 'Léna Masson', 18.0, 'F010'),
                                                          ('S049', 'Raphaël Sanchez', 13.7, 'F010'),
                                                          ('S050', 'Océane Perrot', 15.3, 'F010');

-- Vérification des insertions
SELECT 'Formations insérées : ' || COUNT(*) FROM Formation;
SELECT 'Étudiants insérés : ' || COUNT(*) FROM Student;
