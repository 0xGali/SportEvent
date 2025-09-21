package com.sportevent.webapp.repository;

import com.sportevent.webapp.CustomProperties;
import com.sportevent.webapp.model.Utilisateur;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Component
public class UtilisateurProxy {

    @Autowired
    private CustomProperties props;

    /**
     * Get all Utilisateurs
     * @return An iterable of all users
     */
    public Iterable<Utilisateur> getUtilisateurs() {

        String baseApiUrl = props.getApiUrl();
        String getUtilisateursUrl = baseApiUrl + "/getUtilisateurs";

        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<Iterable<Utilisateur>> response = restTemplate.exchange(
                getUtilisateursUrl,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<Iterable<Utilisateur>>() {}
        );

        log.debug("Get Utilisateurs call " + response.getStatusCode().toString());

        return response.getBody();
    }

    /**
     * Get 1 Utilisateur based on the id
     * @return An iterable of all users
     */
    public Utilisateur getUtilisateur(int id) {

        String baseApiUrl = props.getApiUrl();
        String getUtilisateurUrl = baseApiUrl + "/getUtilisateur/"+Integer.toString(id);

        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<Utilisateur> response = restTemplate.exchange(
                getUtilisateurUrl,
                HttpMethod.GET,
                null,
                Utilisateur.class
        );

        log.debug("Get Utilisateur call " + response.getStatusCode().toString());

        return response.getBody();
    }

    /**
     * Add a new Utilisateur
     * @param e A new Utilisateur (without an id)
     * @return The Utilisateur full filled (with an id)
     */
    public Utilisateur createUtilisateur(Utilisateur e) {
        String baseApiUrl = props.getApiUrl();
        String createUtilisateurUrl = baseApiUrl + "/addUtilisateur";

        RestTemplate restTemplate = new RestTemplate();
        HttpEntity<Utilisateur> request = new HttpEntity<Utilisateur>(e);
        ResponseEntity<Utilisateur> response = restTemplate.exchange(
                createUtilisateurUrl,
                HttpMethod.POST,
                request,
                Utilisateur.class);

        log.debug("Create Utilisateur call " + response.getStatusCode().toString());

        return response.getBody();
    }

    /**
     * Update an utilisateur - using the PUT HTTP Method.
     * @param e Existing utilisateur to update
     */
    public Utilisateur updateUtilisateur(Utilisateur e) {
        String baseApiUrl = props.getApiUrl();
        String updateUtilisateurUrl = baseApiUrl + "/updateUtilisateur/" + e.getId_user();

        RestTemplate restTemplate = new RestTemplate();
        HttpEntity<Utilisateur> request = new HttpEntity<Utilisateur>(e);
        ResponseEntity<Utilisateur> response = restTemplate.exchange(
                updateUtilisateurUrl,
                HttpMethod.PUT,
                request,
                Utilisateur.class);

        log.debug("Update Utilisateur call " + response.getStatusCode().toString());

        return response.getBody();
    }
}
