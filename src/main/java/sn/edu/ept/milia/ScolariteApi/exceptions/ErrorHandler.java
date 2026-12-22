package sn.edu.ept.milia.ScolariteApi.exceptions;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class ErrorHandler {

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ErrorResponse> apiErrorHandler(ApiException ex){
        ErrorResponse response=ex.getResponse();
        return ResponseEntity.status(response.code()).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> erreurInconnu(Exception e){
        String msgInterne ="Erreur "+e.getClass()+" msg="+e.getMessage();
        log.error(msgInterne);
        return ResponseEntity.status(550).body("Une erreur est survenue merci de contacter le SAV si ca persiste");
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> erreurInconnu(HttpMessageNotReadableException e){
        ErrorResponse response=new ErrorResponse(490,"Le message n'est pas au format json");
        return ResponseEntity.status(response.code()).body(response);
    }
}
