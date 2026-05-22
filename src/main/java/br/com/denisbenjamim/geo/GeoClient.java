package br.com.denisbenjamim.geo;

import java.util.List;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;

@Path("/search")
@RegisterRestClient(configKey = "geo")
public interface GeoClient {

    @GET
    List<GeoDto> buscar(@QueryParam("q") String cidade,
                        @QueryParam("format") @DefaultValue("json") String format,
                        @QueryParam("limit") @DefaultValue("1") Integer limit);
}
