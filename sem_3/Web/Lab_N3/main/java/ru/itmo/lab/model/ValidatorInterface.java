package ru.itmo.lab.model;

public interface ValidatorInterface
{
    boolean validateX( String strX ) throws NullPointerException, NumberFormatException;
    boolean validateY( String strY ) throws NullPointerException, NumberFormatException;
    boolean validateR( String strR ) throws NullPointerException, NumberFormatException;
}
