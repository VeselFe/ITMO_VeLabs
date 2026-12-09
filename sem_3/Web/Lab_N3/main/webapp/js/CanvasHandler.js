const errorBox = document.getElementById("error-box");

function getSelectedR()
{
    const selectedRadio = document.querySelector('input[name="r"]:checked');

    return selectedRadio ? parseFloat(selectedRadio.value) : null;
}

canvas.addEventListener("click", (event) => {
    const rVal = getSelectedR();

    if( rVal === null || isNaN(rVal) )
    {
        if( errorBox )
        {
            errorBox.textContent = "Невозможно определить координаты точки: выберите радиус R";
        }
        return;
    }

    if( errorBox )
    {
        errorBox.textContent = "";
    }

    // вычисляем координаты клика внутри canvas
    const rect = canvas.getBoundingClientRect();

    const scaleX = canvas.width / rect.width;
    const scaleY = canvas.height / rect.height;

    const clickX = (event.clientX - rect.left) * scaleX;
    const clickY = (event.clientY - rect.top) * scaleY;

    // переводим пиксели в реальные координаты
    const mathX = (((clickX - X0) / R) * rVal).toFixed(1);
    const mathY = (((Y0 - clickY) / R) * rVal).toFixed(1);

    // отправляем GET-запрос
    const form = document.getElementById("point-form");
    const actionUrl = form ? form.getAttribute("action") : "controller";

    const queryParams = new URLSearchParams({
        x: mathX,
        y: mathY,
        r: rVal
    });

    window.location.href = `${actionUrl}?${queryParams.toString()}`;
});