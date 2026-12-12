// El backend se publica en el puerto 8089 del mismo servidor
const API_URL = `http://${window.location.hostname}:8089/test`;

document.getElementById('probar').addEventListener('click', async () => {
    const salida = document.getElementById('resultado');
    salida.textContent = 'Consultando...';
    try {
        const res = await fetch(API_URL);
        salida.textContent = JSON.stringify(await res.json(), null, 2);
    } catch (err) {
        salida.textContent = `Error al consultar ${API_URL}: ${err.message}`;
    }
});
