package br.com.denisbenjamim.sns;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.SubscribeRequest;

@ApplicationScoped
public class SNSService {
    @Inject
    SnsClient snsClient;

    String topicArn = "arn:aws:sns:us-east-2:960154456546:aula-classe";

    public void publicar(String mensagem) {
        snsClient.publish(p -> p
            .topicArn(topicArn)
            .message(mensagem)
        );
    }

    public void inscrever(String email) {
        snsClient.subscribe(
            SubscribeRequest.builder()
                .topicArn(topicArn)
                .protocol("email")
                .endpoint(email)
            .build()
        );
    }
}
