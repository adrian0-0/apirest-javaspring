package br.com.erudio.rest_with_spring_boot_and_java_erudio.execption;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class UnussortedMathOperationException extends RuntimeException {
    public UnussortedMathOperationException(String message) {
        super(message);
    }
}
