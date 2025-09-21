BEGIN TRANSACTION;

GRANT SELECT ON TABLE Utilisateur TO eventadmin;
GRANT SELECT ON TABLE Participation TO eventadmin;
GRANT SELECT ON TABLE Evenement TO eventadmin;

GRANT DELETE ON TABLE Utilisateur TO eventadmin;
GRANT DELETE ON TABLE Participation TO eventadmin;
GRANT DELETE ON TABLE Evenement TO eventadmin;

GRANT INSERT ON TABLE Utilisateur TO eventadmin;
GRANT INSERT ON TABLE Participation TO eventadmin;
GRANT INSERT ON TABLE Evenement TO eventadmin;

GRANT UPDATE ON TABLE Utilisateur TO eventadmin;
GRANT UPDATE ON TABLE Participation TO eventadmin;
GRANT UPDATE ON TABLE Evenement TO eventadmin;

GRANT USAGE ON SEQUENCE evenement_id_event_seq TO eventadmin;
GRANT USAGE ON SEQUENCE utilisateur_id_user_seq TO eventadmin;

COMMIT;


