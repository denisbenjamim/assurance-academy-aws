package br.com.denisbenjamim.sns;

import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import jakarta.inject.Inject;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("/sns")
@Tag(name = "SNS", description = "Recursos relacionados à gestão de tópicos e assinaturas do Amazon SNS")
public class SNSResource {

    @Inject
    SNSService snsService;

    @POST
    @Path("/sns/enviar")
    public void snsEnviar(@FormParam("mensagem") String mensagem) {
        snsService.publicar(mensagem);
    }

    @POST
    @Path("/sns/inscrever")
    public void snsInscrever(@FormParam("email") String email) {
        snsService.inscrever(email);
    }

}