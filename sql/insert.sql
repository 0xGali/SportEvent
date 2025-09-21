BEGIN TRANSACTION;

INSERT INTO Utilisateur(prenom, nom) VALUES
('Grenadine','Zidane'),
('Antoine','Rizzmann'),
('Lilian','Tu-rames'),
('Lionel','Maisnon'),
('Rizztiano','Gronaldo');

INSERT INTO Evenement(libelle, date_event, id_arbitre) VALUES
('1v1 ping pong', TO_DATE('17/12/2025', 'DD/MM/YYYY'), null),
('tournoi foot', TO_DATE('09/10/2025', 'DD/MM/YYYY'),3),
('Remise Ballon d''or',TO_DATE('02/01/2026', 'DD/MM/YYYY'),1);

INSERT INTO Participation(id_user, id_event) VALUES
(4,1),
(5,1),
(1,2),
(2,2),
(4,2),
(5,2);
COMMIT;