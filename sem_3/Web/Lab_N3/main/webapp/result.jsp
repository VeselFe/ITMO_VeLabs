<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Результат проверки точки</title>
    <link rel="stylesheet" href="css/lab3-styles.css">
<%--    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"> --%>
</head>
<body>

    <header>
        <h1> Результат проверки попадания точки </h1>
    </header>

    <main>
        <c:choose>
<%-- Если AreaCheckServlet передал объект currentResult --%>
            <c:when test="${not empty currentResult}">
                <table id="results">
                    <thead>
                        <tr>
                            <th> Параметр </th>
                            <th> Значение </th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <th> Координата X </th>
                            <td> ${currentResult.getX()} </td>
                        </tr>
                        <tr>
                            <th> Координата Y </th>
                            <td> ${currentResult.getY()} </td>
                        </tr>
                        <tr>
                            <th> Радиус R </th>
                            <td> ${currentResult.getR()} </td>
                        </tr>
                        <tr>
                            <th> Результат </th>
                            <td id="moment_result" class="${currentResult.isSuccess() ? 'hit' : 'miss'}">
                                <strong> ${currentResult.isSuccess() ? 'Точка попала в область' : 'Точка не попала в область'} </strong>
                            </td>
                        </tr>
                        <tr>
                            <th> Время запроса </th>
                            <td class="time" data-timestamp="${currentResult.getCreationTime()}">
                                ${currentResult.getCreationTime()}
                            </td>
                        </tr>
                        <tr>
                            <th> Время работы </th>
                            <td> ${currentResult.getExecutionTime() * 0.001} мс </td>
                        </tr>
                    </tbody>
                </table>
            </c:when>

<%-- если /result.jsp напрямую без данных --%>
            <c:otherwise>
                <div class="error-message">
                    Нет данных для отображения. Выполните проверку через главную форму.
                </div>
            </c:otherwise>
        </c:choose>

<%-- ссылка возврата --%>
        <div class="navigation-links">
            <a href="${pageContext.request.contextPath}/controller" class="back-btn">
                Вернуться к форме проверки
            </a>
        </div>
    </main>

<!-- форматирование времени-->
    <script src="js/TimeFormatter.js"></script>

</body>
</html>