package br.com.denisbenjamim.dynamodb;

import java.util.Map;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;
import software.amazon.awssdk.services.dynamodb.model.PutItemRequest;
import software.amazon.awssdk.services.dynamodb.model.ScanRequest;
import software.amazon.awssdk.services.dynamodb.model.ScanResponse;


@ApplicationScoped
public class DynamoDBService {

    @Inject
    DynamoDbClient dynamoDbClient;
    final String tabela = "aws-classe-tabela";

    public void lerDados() {
        ScanRequest request = ScanRequest.builder()
                .tableName(tabela)
                .build();

        ScanResponse response = dynamoDbClient.scan(request);

        System.out.println(response.items());
    }

    public void salvar(String chave, String valor) {

        Map<String, AttributeValue> item = Map.of(
                "chave", AttributeValue.fromS(chave),
                "valor", AttributeValue.fromS(valor));

        PutItemRequest request = PutItemRequest.builder()
                .tableName(tabela)
                .item(item)
                .build();

        dynamoDbClient.putItem(request);

        System.out.println("Cliente salvo com sucesso!");
    }
}
