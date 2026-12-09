package ru.itmo.lab.model;

public class PointValidator
{
    private String errorMessage;
    private Point point;

    public boolean validate( ValidatorInterface validator, String x, String y, String r )
    {
        try
        {
            if( !validator.validateX( x ) )
            {
                errorMessage = "Некорректное значение для X: " + x;
                return false;
            }
            if( !validator.validateY( y ) )
            {
                errorMessage = "Некорректное значение для Y: " + y;
                return false;
            }
            if( !validator.validateR( r ) )
            {
                errorMessage = "Некорректное значение для R: " + r;
                return false;
            }
        }
        catch( NullPointerException e )
        {
            errorMessage = "Отсутствует значение параметра.";
            return false;
        }
        catch( NumberFormatException e )
        {
            errorMessage = "Некорректный формат параметра.";
            return false;
        }

        point = new Point( Double.parseDouble(x), Double.parseDouble(y), Double.parseDouble(r) );

        return true;
    }

    public String getErrorMessage() { return errorMessage; }
    public Point getPoint() { return point; }
}
