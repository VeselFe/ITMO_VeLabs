<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<jsp:useBean id="resultBean" class="ru.itmo.lab.model.ResultBean" scope="session" />

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title> Лабораторная работа №3 </title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/lab3-styles.css">
</head>
<body>

    <header id='titleBox'>
        <h1> Веселов Фёдор Евгеньевич | Группа: P3232 | Вариант: 456714 </h1>
    </header>

    <main>

<!-- Блок вывода ошибок -->
        <div id="error-box" class="error-message ${empty errorMessage ? 'hidden' : ''}">
            <c:out value="${errorMessage}" />
        </div>

        <div class="content">
<!-- Интерактивный график области -->
            <div class="canvas-container">
                <canvas id="canvas" width="600" height="400"></canvas>
            </div>

<!-- Форма ввода параметров -->
            <form id="point-form" action="${pageContext.request.contextPath}/controller" method="GET">
                <div class="form-group">
                    <label for="x-input"> Координата X: </label>
                    <input type="text" maxlength="8" id="x-input" name="x" placeholder="-5 до 5" />
                </div>

                <div class="yGroup">
                    <span> Координата Y: </span>
                    <label> <input type="checkbox" name="y" value="-4"> -4 </label>
                    <label> <input type="checkbox" name="y" value="-3"> -3 </label>
                    <label> <input type="checkbox" name="y" value="-2"> -2 </label>
                    <label> <input type="checkbox" name="y" value="-1"> -1 </label>
                    <label> <input type="checkbox" name="y" value="0"> 0 </label>
                    <label> <input type="checkbox" name="y" value="1"> 1 </label>
                    <label> <input type="checkbox" name="y" value="2"> 2 </label>
                    <label> <input type="checkbox" name="y" value="3"> 3 </label>
                    <label> <input type="checkbox" name="y" value="4"> 4 </label>
                </div>

                <div class="rGroup">
                    <span> Радиус R: </span>
                    <label> <input type="checkbox" name="r" value="1">   1   </label>
                    <label> <input type="checkbox" name="r" value="1.5"> 1.5 </label>
                    <label> <input type="checkbox" name="r" value="2">   2   </label>
                    <label> <input type="checkbox" name="r" value="2.5"> 2.5 </label>
                    <label> <input type="checkbox" name="r" value="3">   3   </label>
                </div>

                <button type="submit"> Проверить </button>
            </form>
        </div>

<!-- Таблица истории -->
        <section class="history">
            <table id="results">
                <thead>
                    <tr>
                        <th> X </th>
                        <th> Y </th>
                        <th> R </th>
                        <th> Результат     </th>
                        <th> Время запроса </th>
                        <th> Время работы  </th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="item" items="${resultBean.getResults()}">
                        <tr>
                            <td> ${item.x} </td>
                            <td> ${item.y} </td>
                            <td> ${item.r} </td>
                            <td class="${item.success ? 'hit' : 'miss'}">
                                ${item.success ? 'Попала' : 'Не попала'}
                            </td>
                            <td class="time" data-timestamp="${item.creationTime}"> ${item.creationTime} </td>
                            <td>
                                <fmt:formatNumber value="${item.executionTime * 0.001}" maxFractionDigits="3" minFractionDigits="1" /> мс
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </section>
    </main>

<!-- Передаём историю в JS для отрисовки -->
    <script>
        const savedPoints = [
            <c:forEach var="item" items="${resultBean.results}" varStatus="loop">
                { x: ${item.x}, y: ${item.y}, r: ${item.r}, success: ${item.success} }${!loop.last ? ',' : ''}
            </c:forEach>
        ];
        const controllerUrl = "${pageContext.request.contextPath}/controller";
    </script>
    <script src="${pageContext.request.contextPath}/js/CreateField.js"></script>
    <script src="${pageContext.request.contextPath}/js/TimeFormatter.js"></script>
    <script src="${pageContext.request.contextPath}/js/CanvasHandler.js"></script>
    <script src="${pageContext.request.contextPath}/js/FormHandler.js"></script>

</body>

</html>