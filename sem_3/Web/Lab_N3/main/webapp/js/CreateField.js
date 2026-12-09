const R = 100;

const X0 = 300;
const Y0 = 200;
const weight = 250;
const height = 175;
const canvas = document.getElementById("canvas");
const creatorField = canvas.getContext("2d");

function drawArea( curR = null ) 
{
    creatorField.clearRect(0, 0, canvas.width, canvas.height);

    // квадрат
    creatorField.fillStyle = "#5BC0EB";
    creatorField.fillRect(X0, Y0, -R, -R/2);

    // Треугольник
    creatorField.beginPath();
    creatorField.moveTo(X0, Y0);
    creatorField.lineTo(X0 + R, Y0);
    creatorField.lineTo(X0, Y0 - R);
    creatorField.closePath();
    creatorField.fillStyle = "#5BC0EB";
    creatorField.fill();

    // Сектор круга
    creatorField.beginPath();
    creatorField.moveTo(X0, Y0);
    creatorField.arc( X0, Y0, R, 0, Math.PI / 2 );
    creatorField.closePath();
    creatorField.fillStyle = "#5BC0EB";
    creatorField.fill();

    // Оси
    creatorField.beginPath();
    creatorField.moveTo(X0, Y0);
    creatorField.lineTo(X0, Y0 - height);
    creatorField.lineTo(X0, Y0 + height);
    creatorField.moveTo(X0, Y0);
    creatorField.lineTo(X0 + weight, Y0);
    creatorField.lineTo(X0 - weight, Y0);
    creatorField.strokeStyle = "#333";
    creatorField.stroke();

    // стрелка ox
    creatorField.beginPath();
    creatorField.moveTo(X0 + weight, Y0);
    creatorField.lineTo(X0 + weight - 10, Y0 - 5);
    creatorField.lineTo(X0 + weight - 10, Y0 + 5);
    creatorField.closePath();
    creatorField.fillStyle = "#000";
    creatorField.fill();

    // стрелка oy
    creatorField.beginPath();
    creatorField.moveTo(X0, Y0 - height);
    creatorField.lineTo(X0 - 5, Y0 - height + 10);
    creatorField.lineTo(X0 + 5, Y0 - height + 10);
    creatorField.closePath();
    creatorField.fillStyle = "#000";
    creatorField.fill();

    // Метки возле стрелок
    creatorField.font = "14px Arial";
    creatorField.fillStyle = "#000";
    creatorField.fillText("X", X0 + weight - 15, Y0 - 10);
    creatorField.fillText("Y", X0 + 10, Y0 - height + 15);

    drawMarks(creatorField, X0, Y0, R, curR);

    drawPoints( curR );
}

function drawPoints( curR )
{
    if( typeof savedPoints === "undefined" || !Array.isArray( savedPoints ) ) return;

    savedPoints.forEach( pt => {
        const activeR = curR || pt.r;
        if( !activeR ) return;

        const px = X0 + (pt.x / activeR) * R;
        const py = Y0 - (pt.y / activeR) * R;

        creatorField.beginPath();
        creatorField.arc(px, py, 4, 0, Math.PI * 2);
        creatorField.fillStyle = pt.success ? "#28a745" : "#dc3545";
        creatorField.fill();
        creatorField.strokeStyle = "#000";
        creatorField.stroke();
    });
}

function drawMarks( creatorMarks, X0, Y0, R, curR = null )
{
    creatorMarks.font = "12px Arial";
    creatorMarks.fillStyle = "#000";
    creatorMarks.strokeStyle = "#000";
    creatorMarks.lineWidth = 1;

    const markLen = 3;

    const xPoints = [
        { val: -R, text: curR ? (-curR).toString() : "-R" },
        { val: -R / 2, text: curR ? (-curR / 2).toString() : "-R/2" },
        { val: R / 2, text: curR ? (curR / 2).toString() : "R/2" },
        { val: R, text: curR ? curR.toString() : "R" }
    ];

    xPoints.forEach( p => {
        creatorMarks.beginPath();
        creatorMarks.moveTo(X0 + p.val, Y0 - markLen);
        creatorMarks.lineTo(X0 + p.val, Y0 + markLen);
        creatorMarks.stroke();
        creatorMarks.fillText(p.text, X0 + p.val - 10, Y0 - 10);
    });

    const yPoints = [
        { val: -R, text: curR ? (-curR).toString() : "-R" },
        { val: -R / 2, text: curR ? (-curR / 2).toString() : "-R/2" },
        { val: R / 2, text: curR ? (curR / 2).toString() : "R/2" },
        { val: R, text: curR ? curR.toString() : "R" }
    ];

    yPoints.forEach(p => {
        creatorMarks.beginPath();
        creatorMarks.moveTo(X0 - markLen, Y0 - p.val);
        creatorMarks.lineTo(X0 + markLen, Y0 - p.val);
        creatorMarks.stroke();
        creatorMarks.fillText(p.text, X0 + 10, Y0 - p.val + 4);
    });
}

canvas.addEventListener("click", (event) => {
    const selectedRadio = document.querySelector('input[name="r"]:checked');
    const errorBox = document.getElementById("error-box");

    if( !selectedRadio )
    {
        if( errorBox )
        {
            errorBox.textContent = "Невозможно определить координаты точки: сначала выберите радиус R.";
        }
        return;
    }

    const rVal = parseFloat( selectedRadio.value );
    const rect = canvas.getBoundingClientRect();
    const clickX = event.clientX - rect.left;
    const clickY = event.clientY - rect.top;

    // Перевод пикселей в математические координаты (X, Y)
    const mathX = (((clickX - X0) / R) * rVal).toFixed(3);
    const mathY = (((Y0 - clickY) / R) * rVal).toFixed(3);

    window.location.href = `${controllerUrl}?x=${encodeURIComponent(mathX)}&y=${encodeURIComponent(mathY)}&r=${encodeURIComponent(rVal)}`;
});

// перерисовываем график с R
document.querySelectorAll('input[name="r"]').forEach(radio => {
    radio.addEventListener("change", () => {
        const errorBox = document.getElementById("error-box");
        if( errorBox ) errorBox.textContent = "";
        drawArea(parseFloat(radio.value));
    });
});

// первичная отрисовка при загрузке страницы
const initialRadio = document.querySelector('input[name="r"]:checked');
drawArea(initialRadio ? parseFloat(initialRadio.value) : null);