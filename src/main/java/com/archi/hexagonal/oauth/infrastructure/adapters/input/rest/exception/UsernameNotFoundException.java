package com.archi.hexagonal.oauth.infrastructure.adapters.input.rest.exception;

public class UsernameNotFoundException extends RuntimeException{
    public UsernameNotFoundException(String msg){
        super(msg);
    }
}
