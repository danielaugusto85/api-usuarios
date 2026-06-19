package br.com.cotiinformatica.api_usuarios.exceptions;

public class SenhaInvalidaException extends RuntimeException {

    /*
      Implementar um método para retornar a mensagem
      de erro padrão desta classe de exceção
     */

     @Override
     public String getMessage() {
      return "A senha deve ter pelo menos uma letra maiúscula, uma letra minúscula," +
              " um número, um símbolo e no mímino 8 caracteres.";
     }
}
