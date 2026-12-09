package ru.itmo.lab.model;

public class CheckArea implements CheckService
{
    public PointResult checkPoint( Point point )
    {
        long startTime = System.nanoTime();
        boolean success = isPointInArea(point);
        long executionTimeNs = System.nanoTime() - startTime;

        return new PointResult(point, success, executionTimeNs);
    }

    private boolean isPointInArea( Point point )
    {
        double x = point.getX();
        double y = point.getY();
        double r = point.getR();

        if( x >= 0 && y <= 0 && (x * x + y * y <= r * r) )
            return true;
        if( x <= 0 && x >= -r && y >= 0 && y <= r / 2 )
            return true;
        if( x >= 0 && y >= 0 && (x + y <= r) )
            return true;
        return false;
    }
}
