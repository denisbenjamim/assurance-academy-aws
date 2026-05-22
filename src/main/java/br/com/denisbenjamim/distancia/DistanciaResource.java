package br.com.denisbenjamim.distancia;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("/distancia")
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Distância", description = "Recursos relacionados ao cálculo de distância entre pontos geográficos")
public class DistanciaResource {

    @Inject
    DistanciaService distanciaService;

    @GET
    @Operation(summary = "Calcula a distância entre dois pontos geográficos",
               description = "Fornece as coordenadas de dois pontos (latitude e longitude) e retorna a distância entre eles em quilômetros.")
    public DistanciaResponse calcular(
            @QueryParam("lat1") double lat1,
            @QueryParam("lon1") double lon1,
            @QueryParam("lat2") double lat2,
            @QueryParam("lon2") double lon2) {

        double distancia = distanciaService.calcular(lat1, lon1, lat2, lon2);

        return new DistanciaResponse(distancia);
    }

    public record DistanciaResponse(double distanciaKm) {}
}
