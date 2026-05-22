package br.com.denisbenjamim.geo;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/geo")
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Geolocalização", description = "Recursos relacionados à consulta de informações geográficas utilizando a API Nominatim do OpenStreetMap")
public class GeoResource {

    @Inject
    @RestClient
    GeoClient client;

    @GET
    @Path("/{cidade}")
    @Operation(summary = "Consulta informações geográficas de uma cidade",
               description = "Fornece o nome de uma cidade e retorna as informações geográficas associadas, como latitude e longitude.")
    public GeoDto buscar(@PathParam("cidade") String cidade) {
        return client.buscar(cidade, "json", 1).getFirst();
    }
}