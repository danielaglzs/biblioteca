package mx.edu.utez.biblioteca.client;

import mx.edu.utez.biblioteca.dto.auxiliary.AuxFineRequest;
import mx.edu.utez.biblioteca.dto.auxiliary.AuxFineResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component
public class AuxClient {

    private final RestClient restClient;

    public AuxClient(RestClient auxRestClient) {
        this.restClient = auxRestClient;
    }

    public Integer getFinePerDay(String section) {
        try {
            AuxFineRequest request =
                    new AuxFineRequest(section, 0);

            AuxFineResponse response = restClient
                    .post()
                    .uri("/fines/calculate")
                    .body(request)
                    .retrieve()
                    .body(AuxFineResponse.class);

            return response != null ? response.finePerDay() : null;

        } catch (RestClientException ex) {
            return null;
        }
    }
}
