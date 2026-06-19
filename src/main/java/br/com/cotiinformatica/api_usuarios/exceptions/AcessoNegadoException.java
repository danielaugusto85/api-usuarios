package br.com.cotiinformatica.api_usuarios.exceptions;

public class AcessoNegadoException extends RuntimeException {

      /*
        Método para retornar a mensagem de erro
        quando o usuário não for autenticado
       */

      @Override
      public String getMessage() {
        return "Acesso Negado.";
      }
}
