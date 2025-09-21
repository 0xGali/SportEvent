begin transaction;
CREATE TABLE Utilisateur(
    id_user SERIAL PRIMARY KEY,
    prenom VARCHAR(30),
    nom VARCHAR(30)
);

CREATE TABLE Evenement(
    id_event SERIAL PRIMARY KEY,
    libelle VARCHAR(50),
    date_event DATE,
    id_arbitre INTEGER REFERENCES Utilisateur(id_user)
);

CREATE TABLE Participation(
    id_user INTEGER REFERENCES Utilisateur(id_user),
    id_event INTEGER REFERENCES Evenement(id_event),
	PRIMARY KEY (id_user, id_event)
);
commit;