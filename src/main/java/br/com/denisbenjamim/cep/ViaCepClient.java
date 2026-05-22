package br.com.denisbenjamim.cep;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/ws")
@RegisterRestClient(configKey = "viacep")
public interface ViaCepClient {

     @GET
    @Path("/{cep}/json")
    CepDto buscar(@PathParam("cep") String cep);
}