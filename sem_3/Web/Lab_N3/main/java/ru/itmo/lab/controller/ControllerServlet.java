package ru.itmo.lab.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "ControllerServlet", urlPatterns = {"/controller"})
public class ControllerServlet extends HttpServlet
{
    private static final String AREA_CHECK_PATH = "AreaCheckServlet";
    private static final String INDEX_JSP_PATH = "/index.jsp";
    public static final String CONTROLLER_ATTR = "fromController";

    @Override
    protected void doGet( HttpServletRequest request, HttpServletResponse response ) throws ServletException, IOException
    {
        String x = request.getParameter("x");
        String y = request.getParameter("y");
        String r = request.getParameter("r");

        if( isPresent(x) && isPresent(y) && isPresent(r) )
        {
            request.setAttribute(CONTROLLER_ATTR, true);
            request.getServletContext().getNamedDispatcher(AREA_CHECK_PATH).forward(request, response);
        }
        else
        {
            request.getRequestDispatcher(INDEX_JSP_PATH).forward(request, response);
        }
    }

    private boolean isPresent( String param )
    {
        return param != null && !param.trim().isEmpty();
    }
}