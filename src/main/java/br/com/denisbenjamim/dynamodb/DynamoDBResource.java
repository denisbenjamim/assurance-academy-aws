package br.com.denisbenjamim.dynamodb;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;


@Path("/dynamodb")
@Tag(name = "DYNAMODB", description = "Processos relacionados ao banco de dados DynamoDB")
public class DynamoDBResource {
    @Inject
    DynamoDBService dynamoDBService;

    @GET
    @Path("/ler")
    @Operation(summary = "Teste de conexão com o banco de dados", description = "Realiza um teste de conexão com o banco de dados DynamoDB e retorna uma mensagem de sucesso ou falha.")
    public void testeConexao() {
        dynamoDBService.lerDados();
    }

    @POST
    @Path("/enviar")
    @Operation(summary = "Envia dados para o banco de dados", description = "Envia dados para o banco de dados DynamoDB e retorna uma mensagem de sucesso ou falha.")
    public void enviar(@QueryParam("chave") String chave, @QueryParam("valor") String valor) {
        dynamoDBService.salvar(chave, valor);
    }
}
