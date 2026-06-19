package br.com.cotiinformatica.api_usuarios.exceptions;

public class EmailJaCadastradoException extends RuntimeException {

    /*
        Implementar um método para retornar a mensagem
        de erro padrão desta classe de exceção
     */

    @Override
    public String getMessage() {
        return "O email informado já está cadastrado. Por favor, informe outro email.";
    }
}
