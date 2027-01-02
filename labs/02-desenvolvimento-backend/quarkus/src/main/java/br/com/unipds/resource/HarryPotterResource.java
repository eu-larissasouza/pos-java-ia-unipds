package br.com.unipds.resource;

import br.com.unipds.service.HarryPotterService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@Path("/harrypotter")
@Produces(MediaType.APPLICATION_JSON)
public class HarryPotterResource {

    @RestClient
    HarryPotterService harryPotterService;

    @GET
    @Path("/houses")
    public String getHouses(){
        return harryPotterService.getHouses();
    }
}
