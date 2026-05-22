package br.com.denisbenjamim.cep;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/cep")
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "CEP", description = "Recursos relacionados à consulta de informações de CEP utilizando a API ViaCEP")
public class CepResource {

    @Inject
    @RestClient
    ViaCepClient viaCepClient;

    

//    @Inject
//    MysqlService mysqlService;

    @GET
    @Path("/{cep}")
    @Operation(summary = "Consulta informações de um CEP", description = "Fornece um CEP e retorna as informações associadas, como logradouro, bairro, cidade e estado.")
    public CepDto buscar(String cep) {
        // Instant inicio = Instant.now();
        CepDto buscar = viaCepClient.buscar(cep);

        // long duracao = java.time.Duration.between(inicio, Instant.now()).toMillis();
        // mysqlService.inserir(duracao, buscar);
        
       return buscar;
    }

   
}