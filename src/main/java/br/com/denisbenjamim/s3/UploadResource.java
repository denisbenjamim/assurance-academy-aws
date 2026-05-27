package br.com.denisbenjamim.s3;

import java.util.List;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import io.quarkus.arc.profile.IfBuildProfile;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.ListObjectsV2Request;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@IfBuildProfile("prod")
@Path("/upload")
@Produces(MediaType.APPLICATION_JSON)
public class UploadResource {


    @Inject
    S3Client s3Client;

    @ConfigProperty(name = "bucket.name")
    String bucketName;

    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    public UploadResponse enviar(UploadForm form) {
        var fileBytes = form.file;
        var request = PutObjectRequest.builder()
            .bucket(bucketName)
            .key("Java Class/"+fileBytes.fileName())
            .contentType(fileBytes.contentType())
        .build();

        s3Client.putObject(
            request,
            RequestBody.fromFile(fileBytes.uploadedFile())
        );

        return new UploadResponse(
                fileBytes.fileName(),
                "enviado com sucesso");
    }

    @GET
    @Path("/listar")
    public List<ArquivoDto> listar() {

        var request = ListObjectsV2Request.builder()
                .bucket(bucketName)
                .prefix("Java Class/")
                .build();

        var response = s3Client.listObjectsV2(request);

        return response.contents()
                .stream()
                .map(obj -> new ArquivoDto(
                        obj.key(),
                        obj.size(),
                        obj.lastModified().toString()))
                .toList();
    }

    public record UploadResponse(
        String arquivo, 
        String status
    ) {}

    public record ArquivoDto(
            String nome,
            Long tamanho,
            String ultimaModificacao) {
    }
}
