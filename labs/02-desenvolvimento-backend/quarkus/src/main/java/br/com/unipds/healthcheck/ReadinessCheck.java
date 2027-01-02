package br.com.unipds.healthcheck;

import br.com.unipds.service.HarryPotterService;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Readiness;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@Readiness
public class ReadinessCheck implements HealthCheck {

    @RestClient
    HarryPotterService potterServices;

    @Override
    public HealthCheckResponse call() {

        if (potterServices.getHouses().contains(HarryPotterService.MSG_ERROR)) {
            return HealthCheckResponse.down("NÃO ESTOU PRONTO");
        } else {
            return HealthCheckResponse.up("ESTOU PRONTO");
        }
    }
}