package br.com.unipds;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient(baseUri = "https://potterhead-api.vercel.app/api/")
public interface HarryPotterService {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/houses")
    public String getHouses();
}
