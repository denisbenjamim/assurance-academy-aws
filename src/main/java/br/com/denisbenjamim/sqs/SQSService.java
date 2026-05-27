package br.com.denisbenjamim.sqs;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.services.sqs.model.Message;

@ApplicationScoped
public class SQSService {
    
    final String queueUrl = "https://sqs.us-east-2.amazonaws.com/960154456546/QUARKUS";

    @Inject
    SqsClient sqsClient;

    public void enviar(String messageBody){
        sqsClient.sendMessage(builder -> builder
                .queueUrl(queueUrl)
                .messageBody(messageBody)
        );
    }

    public String ler(){
        final List<Message> messages = sqsClient.receiveMessage(builder -> 
            builder.queueUrl(queueUrl)
                .maxNumberOfMessages(10)
        ).messages();
        
        final StringBuilder sb = new StringBuilder();

        for (Message message : messages) {
            sb.append("Mensagem recebida: ").append(message.body()).append("\n");

            // Exclui a mensagem da fila após processá-la
            sqsClient.deleteMessage(builder -> builder
                .queueUrl(queueUrl)
                .receiptHandle(message.receiptHandle())
            );
        }

        return sb.toString();
    }
    
}
