package br.com.cotiinformatica.api_usuarios.repositories;


import br.com.cotiinformatica.api_usuarios.factories.ConnectionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class UsuarioRepository {

    @Autowired
    private ConnectionFactory connectionFactory;
}
