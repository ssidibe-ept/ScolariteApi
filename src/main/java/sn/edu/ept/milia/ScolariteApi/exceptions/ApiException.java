package sn.edu.ept.milia.ScolariteApi.exceptions;

import lombok.Getter;

@Getter
public class ApiException extends RuntimeException{

    private final ErrorResponse response;
    public ApiException(int code, String msg){
        response=new ErrorResponse(code, msg);
    }

}
