package br.csi.avaliador_de_projetos.infra;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

//@RestControllerAdvice
public class TratadorDeErros {
//    @ExceptionHandler(NoSuchElementException.class) //intercepta todas as exceções levantadas
//    public ResponseEntity tratarErro404() {
//        return ResponseEntity.notFound().build();
//    }
//
//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity tratarErroDadosInvalidos(MethodArgumentNotValidException ex) {
//        List<FieldError> errors = ex.getFieldErrors();
//        List<DadosErroValidacao> dados = new ArrayList<>();
//        for (FieldError fe : errors) {
//            dados.add(new DadosErroValidacao(fe.getField(), fe.getDefaultMessage()));
//        }
//        return ResponseEntity.badRequest().body(dados);
//
//        //valida tipo de retorno de qualquer erro de spring validation
//    }
//
//    //cria registro (objeto dinamico) com esse construtor (recebe string e mensagem)
//    private record DadosErroValidacao(String campo, String mensagem) {}
}
