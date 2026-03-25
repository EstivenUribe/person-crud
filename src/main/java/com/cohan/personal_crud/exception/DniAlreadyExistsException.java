package com.cohan.personal_crud.exception;

public class DniAlreadyExistsException extends RuntimeException {
    public DniAlreadyExistsException(String message) {
        super("El Numero de cedula informado ya existe: " + message);
    }
}
