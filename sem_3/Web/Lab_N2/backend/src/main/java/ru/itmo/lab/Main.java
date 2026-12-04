package ru.itmo.lab;

import com.fastcgi.FCGIInterface;
import ru.itmo.lab.fcgi.FCGIModule;
import ru.itmo.lab.fcgi.MyMethodGet;
import ru.itmo.lab.fcgi.MyMethodPOST;
import ru.itmo.lab.point.Point;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main
{
    private static final List<Point> history = new CopyOnWriteArrayList<>();
    private static final Logger logger = Logger.getLogger(Main.class.getName());
    public static void main( String[] args )
    {
        logger.info("Server starts working..");
        FCGIInterface fcgi = new FCGIInterface();
        while( fcgi.FCGIaccept() >= 0 )
        {
            try
            {
                String method = FCGIInterface.request.params != null ? FCGIInterface.request.params.getProperty("REQUEST_METHOD") : null;
                if( method == null || (!method.equalsIgnoreCase("GET") && !method.equalsIgnoreCase("POST")) )
                {
                    FCGIModule.sendError("Method is not allowed. Only POST, GET requests are allowed.", 405);
                    continue;
                }

                switch( method )
                {
                    case "POST":
                    {
                        MyMethodPOST.post( method, history );
                        break;
                    }
                    case "GET":
                    {
                        MyMethodGet.get( history );
                        break;
                    }
                    default:
                    {
                        logger.info("[ERROR]  Unexpected method");
                        throw new Exception("Unexpected method");
                    }
                }

            }
            catch( NumberFormatException e )
            {
                FCGIModule.sendError("Parameters x, y, r must be valid numbers.", 400);
                logger.log(Level.WARNING, "Parameters x, y, r must be valid numbers.");
            }
            catch( Exception e )
            {
                FCGIModule.sendError("Internal Server Error: " + e.getMessage(), 500);
                logger.log(Level.WARNING, "Internal Server Error: " + e.getMessage());
            }
        }
        logger.info("Server was stopped.");
    }
}
