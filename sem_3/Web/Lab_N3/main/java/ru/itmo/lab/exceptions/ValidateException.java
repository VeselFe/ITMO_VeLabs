package ru.itmo.lab.exceptions;

public class ValidateException extends RuntimeException
{
    public ValidateException(String message) {
        super(message);
    }
}
