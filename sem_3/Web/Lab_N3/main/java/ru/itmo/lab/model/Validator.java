package ru.itmo.lab.model;

public class Validator implements ValidatorInterface
{
    public boolean validateX( String strX ) throws NullPointerException, NumberFormatException
    {
        double x = Double.parseDouble( formatString( strX ) );
        return validateDoubleX( x );
    }
    public boolean validateY( String strY ) throws NullPointerException, NumberFormatException
    {
        double y = Double.parseDouble( formatString( strY ) );
        return validateDoubleY( y );
    }
    public boolean validateR( String strR ) throws NullPointerException, NumberFormatException
    {
        double r = Double.parseDouble( formatString( strR ) );
        return validateDoubleR( r );
    }

    private boolean validateDoubleX( double x )
    {
        if( x <= -5 )
            return false;
        if( x >= 5 )
            return false;
        return true;
    }
    private boolean validateDoubleR( double r )
    {
        double[] mas = {1, 1.5, 2, 2.5, 3};
        for( double n : mas )
            if( n == r )
                return true;
        return false;
    }
    private boolean validateDoubleY( double y )
    {
        double[] mas = {-4, -3, -2, -1, 0, 1, 2, 3, 4};
        for( double n : mas )
            if( n == y )
                return true;
        return false;
    }
    private String formatString( String str )
    {
        return str.trim().replace(',', '.');
    }
}