package ru.itmo.lab.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import ru.itmo.lab.model.*;
import ru.itmo.lab.model.Point;

import java.io.IOException;

public class AreaCheckServlet extends HttpServlet
{
    private static final String RESULT_JSP_PATH = "/result.jsp";
    private static final String INDEX_JSP_PATH = "/index.jsp";
    public static final String RESULT_BEAN_ATTR = "resultBean";

    private final CheckService checker = new CheckArea();

    @Override
    protected void doGet( HttpServletRequest request, HttpServletResponse response ) throws ServletException, IOException
    {
        if( !request.getAttribute(ControllerServlet.CONTROLLER_ATTR).equals(true) )
        {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Прямой доступ к AreaCheckServlet запрещён.");
            return;
        }

        String strX = request.getParameter("x");
        String strY = request.getParameter("y");
        String strR = request.getParameter("r");

        PointValidator validator = new PointValidator();
        if( !validator.validate( new Validator(), strX, strY, strR ) )
        {
            request.setAttribute("errorMessage", validator.getErrorMessage());
            request.getRequestDispatcher( INDEX_JSP_PATH ).forward( request, response );
            return;
        }

        Point point = validator.getPoint();
        if( point == null )
        {
            request.setAttribute("errorMessage", "Ошибка инициализации точки (class Point)");
            request.getRequestDispatcher( INDEX_JSP_PATH ).forward( request, response );
            return;
        }
        PointResult pointResult = checker.checkPoint( point );

        HttpSession session = request.getSession(true);
        ResultBean resultBean = (ResultBean) session.getAttribute( RESULT_BEAN_ATTR );
        if( resultBean == null )
        {
            resultBean = new ResultBean();
            session.setAttribute( RESULT_BEAN_ATTR, resultBean );
        }
        resultBean.addResult( pointResult );

        request.setAttribute("currentResult", pointResult);
        request.getRequestDispatcher( RESULT_JSP_PATH ).forward( request, response );
    }
}