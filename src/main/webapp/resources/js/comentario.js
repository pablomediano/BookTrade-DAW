$(document).ready(function () {

    const $formComentario = $('#formComentario'); // ID específico para este formulario
    const $comentarios = $('#comentarios'); // ID del texto
    const $puntuacion = $('#puntuacion'); // ID del select

    $formComentario.on('submit', function (e) {
        let erroresCount = 0;
        $('.text-danger-cliente').remove(); // Limpia errores previos

        const valComentarios = $comentarios.val().trim();
        if (valComentarios.length < 1) {
            mostrarError($comentarios, 'El comentario NO puede estar vacío.');
            erroresCount++;
        }

        if ($puntuacion.val() === '') {
            mostrarError($puntuacion, 'Debe seleccionar una puntuación.');
            erroresCount++;
        }

        if (erroresCount > 0) {
            e.preventDefault(); // Detiene el envío si hay errores
        }
    });

    function mostrarError($input, mensaje) {
        const $span = $('<span class="text-danger text-danger-cliente"></span>')
            .text(mensaje);
        $input.parent().append($span);
    }


});