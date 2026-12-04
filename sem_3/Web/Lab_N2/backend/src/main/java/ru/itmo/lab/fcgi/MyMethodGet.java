package ru.itmo.lab.fcgi;

import ru.itmo.lab.point.Point;
import ru.itmo.lab.table.Formatter;

import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class MyMethodGet
{
    private static final Logger logger = Logger.getLogger(MyMethodGet.class.getName());

    public static void get( List<Point> history )
    {
        Map<String, String> parameters;
        String requestBody;

        requestBody = FCGIModule.getRequestGET();
        parameters = FCGIModule.getXYRfromGETStr( requestBody );
        if( parameters.isEmpty() )
        {
            FCGIModule.sendError("Expected parameter of request", 400);
            return;
        }
        if( parameters.get("request").equals("CREATE_TABLE") )
        {
            logger.info("[DEBUG]  " + "request for creating table");
            FCGIModule.sendResponse( Formatter.createHTMLTable(history), "text/html", 0 );
            return;
        }
        FCGIModule.sendError("Expected parameter of request", 400);
    }
}
