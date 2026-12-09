function formatAllDates()
{
    const formatter = new Intl.DateTimeFormat('ru-RU', {
        year: 'numeric',
        month: '2-digit',
        day: '2-digit',
        hour: '2-digit',
        minute: '2-digit',
        second: '2-digit'
    });

    document.querySelectorAll('.time').forEach(element => {
        if( !element.dataset.timestamp )
        {
            element.dataset.timestamp = element.textContent.trim();
        }

        const curTime = element.dataset.timestamp;
        if( curTime )
        {
            const date = new Date( curTime );
            if( !isNaN(date.getTime()) )
            {
                element.textContent = formatter.format( date );
            }
        }
    });
}

document.addEventListener('DOMContentLoaded', formatAllDates);
window.addEventListener('focus', formatAllDates);