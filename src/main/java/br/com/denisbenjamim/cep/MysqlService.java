package br.com.denisbenjamim.cep;

import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.sql.DataSource;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.inject.Inject;

public class MysqlService {
    
    @Inject
    DataSource dataSource;

    @Inject
    ObjectMapper objectMapper;

    public void inserir(long duracao, CepDto buscar) {
         String sql = "INSERT INTO cep (response, duracao) VALUES (?, ?)";

        try (Connection con = dataSource.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, objectMapper.writeValueAsString(buscar));
            ps.setLong(2, duracao);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
