package com.cohan.personal_crud.exception;

public class GenderinvalidateException extends RuntimeException {
    public GenderinvalidateException(String message) {
        super("El genero es masculino (m) o femenino (f): " + message);
    }

}
