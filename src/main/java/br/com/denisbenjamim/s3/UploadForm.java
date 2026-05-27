package br.com.denisbenjamim.s3;

import org.jboss.resteasy.reactive.multipart.FileUpload;

import jakarta.ws.rs.FormParam;

public class UploadForm {
   
    @FormParam("file")
    public FileUpload file;

}