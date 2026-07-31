const observaciones = document.querySelector('#observaciones');
const contador = document.querySelector('#contador');

// Actualiza el contador para que el usuario vea el limite permitido.
if (observaciones && contador) {
    const actualizarContador = () => {
        contador.textContent = `${observaciones.value.length}/180 caracteres`;
    };

    observaciones.addEventListener('input', actualizarContador);
    actualizarContador();
}
