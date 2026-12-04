package ru.itmo.lab.fcgi;

import ru.itmo.lab.point.CheckPoint;
import ru.itmo.lab.point.Point;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class MyMethodPOST
{
    private static final Logger logger = Logger.getLogger(MyMethodPOST.class.getName());

    public static void post( String method, List<Point> history ) throws IOException
    {
        long startTime = System.nanoTime();

        Map<String, String> parameters;
        String requestBody;

        requestBody = FCGIModule.getJsonFromPOST();
        parameters = FCGIModule.getXYRfromPOSTJSON( requestBody );

        logger.info("[WARN]  " + method.toString() + (!parameters.isEmpty() ? parameters.toString() : "NO PARAMETERS") );
        if( !parameters.containsKey("x") || !parameters.containsKey("y") || !parameters.containsKey("r") )
        {
            logger.info("[ERROR] error of request");
            FCGIModule.sendError("Missing required parameters: x, y, r", 400);
            return;
        }

        double x = Double.parseDouble(parameters.get("x"));
        double y = Double.parseDouble(parameters.get("y"));
        double r = Double.parseDouble(parameters.get("r"));
        Point point = new Point(x, y, r);

        if( !point.getErrorMessage().equals("0") )
        {
            FCGIModule.sendError(point.getErrorMessage(), 400);
            return;
        }

        CheckPoint checker =new CheckPoint( point );
        point.setSuccess( checker.checkPoint() );
        point.setCreationTime( checker.getCreationTime() );
        long executionTime = System.nanoTime() - startTime;
        history.add( point );
        FCGIModule.sendResponse( point.toJson(), "application/json", executionTime );
    }
}
