package br.com.denisbenjamim.sqs;

import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import jakarta.inject.Inject;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/sqs")
@Tag(name = "SQS", description = "Recursos relacionados à gestão de filas do Amazon SQS")
public class SQSResource {
    @Inject
    SQSService sqsService;

    @GET
    @Path("/ler")
    public void listar() {
        sqsService.ler();
    }

    @GET
    @Path("/enviar")
    public void enviar(@FormParam("message") String message) {
        sqsService.enviar(message);
    }
}