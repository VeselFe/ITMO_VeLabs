document.addEventListener("DOMContentLoaded", () => {
    const form = document.getElementById("point-form");
    const errorBox = document.getElementById("error-box");
    const xInput = document.getElementById("x-input");
    const yCheckboxes = document.querySelectorAll('input[name="y"]');
    const rCheckboxes = document.querySelectorAll('input[name="r"]');

    function showError( message )
    {
        if( !errorBox ) return;
        errorBox.textContent = message;
        errorBox.classList.remove("hidden");
    }

    function clearError()
    {
        if( !errorBox ) return;
        errorBox.textContent = "";
        errorBox.classList.add("hidden");
    }

    function singleCheckbox( checkboxes )
    {
        checkboxes.forEach( (checkbox) => {
            checkbox.addEventListener("change", () => {
                clearError();
                if( checkbox.checked )
                {
                    checkboxes.forEach( (other) => {
                        if( other !== checkbox )
                        {
                            other.checked = false;
                        }
                    });
                }
            });
        });
    }

    if( xInput )
    {
        xInput.addEventListener("input", clearError);
    }
    singleCheckbox( yCheckboxes );
    singleCheckbox( rCheckboxes );

    if( form )
    {
        form.addEventListener("submit", (event) => {
            clearError();

            const xRaw = xInput ? xInput.value.trim().replace(",", ".") : "";
            if( xRaw === "" || !/^-?\d+(\.\d+)?$/.test( xRaw ) )
            {
                event.preventDefault();
                showError("Координата X должна быть числом");
                return;
            }

            const xVal = parseFloat(xRaw);
            if( isNaN(xVal) || xVal <= -5 || xVal >= 5 )
            {
                event.preventDefault();
                showError("Координата X должна быть от -5 до 5");
                return;
            }

            const selectedY = document.querySelector('input[name="y"]:checked');
            const allowedY = ["-4", "-3", "-2", "-1", "0", "1", "2", "3", "4"];
            if( !selectedY || !allowedY.includes( selectedY.value ) )
            {
                event.preventDefault();
                showError("Выберите корректное значение координаты Y");
                return;
            }

            const selectedR = document.querySelector('input[name="r"]:checked');
            const allowedR = ["1", "1.5", "2", "2.5", "3"];
            if( !selectedR || !allowedR.includes( selectedR.value ) )
            {
                event.preventDefault();
                showError("Выберите значение радиуса R");
                return;
            }
        });
    }
});