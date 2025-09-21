package com.sportevent.webapp.repository;

import com.sportevent.webapp.CustomProperties;
import com.sportevent.webapp.model.Evenement;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Component
public class EvenementProxy {
    @Autowired
    private CustomProperties props;

    /**
     * Get all Utilisateurs
     * @return An iterable of all evenements
     */
    public Iterable<Evenement> getEvenements() {

        String baseApiUrl = props.getApiUrl();
        String getEvenementsUrl = baseApiUrl + "/getEvenements";

        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<Iterable<Evenement>> response = restTemplate.exchange(
                getEvenementsUrl,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<Iterable<Evenement>>() {}
        );

        log.debug("Get Evenement call " + response.getStatusCode().toString());

        return response.getBody();
    }

    /**
     * Get 1 Evenement based on the id
     * @return An iterable of all users
     */
    public Evenement getEvenement(int id) {

        String baseApiUrl = props.getApiUrl();
        String getEvenementUrl = baseApiUrl + "/getEvenement/"+Integer.toString(id);

        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<Evenement> response = restTemplate.exchange(
                getEvenementUrl,
                HttpMethod.GET,
                null,
                Evenement.class
        );

        log.debug("Get Utilisateur call " + response.getStatusCode().toString());

        return response.getBody();
    }
}
