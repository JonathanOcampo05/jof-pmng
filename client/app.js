// La API se consume por el mismo dominio HTTPS a traves del proxy nginx (/api/ -> backend)
const URL = `${window.location.origin}/api/people`;

const tbody = document.getElementById('tbody');
const input = document.getElementById('name');

const findAll = async () => {
    try {
        const res = await fetch(URL, { headers: { Accept: 'application/json' } });
        const result = await res.json();
        tbody.innerHTML = '';
        (result.data || []).forEach(person => {
            const tr = document.createElement('tr');
            const td = document.createElement('td');
            td.textContent = person.name; // textContent evita inyectar HTML
            tr.appendChild(td);
            tbody.appendChild(tr);
        });
    } catch (err) {
        console.error('Error al consultar personas', err);
    }
};

document.getElementById('form').addEventListener('submit', async (e) => {
    e.preventDefault();
    const name = input.value.trim();
    if (!name) return;

    try {
        await fetch(URL, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json', Accept: 'application/json' },
            body: JSON.stringify({ name })
        });
        input.value = '';
        findAll();
    } catch (err) {
        console.error('Error al guardar persona', err);
    }
});

findAll();
