package br.com.erudio.execption;

import java.util.Date;

public record ExceptionResponse(Date timestamp, String message, String details) {
}
