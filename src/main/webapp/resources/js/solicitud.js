$(document).ready(function () {

    // Detectar y validar formulario de CREACIÓN
    const $formCrear = $('#formSolicitud');
    if ($formCrear.length) {
        const $libroDeseado = $('[id$=":libroDeseado"]');
        const $libroOfrecido = $('[id$=":libroOfrecido"]');

        $formCrear.on('submit', function (e) {
            let erroresCount = 0;
            $('.text-danger-cliente').remove();

            if ($libroDeseado.val().trim().length < 1) {
                mostrarError($libroDeseado, 'Debes escribir el libro que deseas');
                erroresCount++;
            }

            if (!$libroOfrecido.val() || $libroOfrecido.val() === 'null' || $libroOfrecido.val() === '') {
                mostrarError($libroOfrecido, 'Debes seleccionar un libro que ofreces');
                erroresCount++;
            }

            if (erroresCount > 0) {
                e.preventDefault();
            }
        });
    }

    // Detectar y validar formulario de EDICIÓN
    const $formEditar = $('#editForm');
    if ($formEditar.length) {
        const $libroDeseadoEdit = $('[id$=":libroDeseadoEdit"]');
        const $libroOfrecidoEdit = $('[id$=":libroOfrecidoEdit"]');

        $formEditar.on('submit', function (e) {
            let erroresCount = 0;
            $('.text-danger-cliente').remove();

            if ($libroDeseadoEdit.val().trim().length < 1) {
                mostrarError($libroDeseadoEdit, 'Debes escribir el libro que deseas');
                erroresCount++;
            }

            if (!$libroOfrecidoEdit.val() || $libroOfrecidoEdit.val() === 'null' || $libroOfrecidoEdit.val() === '') {
                mostrarError($libroOfrecidoEdit, 'Debes seleccionar un libro que ofreces');
                erroresCount++;
            }

            if (erroresCount > 0) {
                e.preventDefault();
            }
        });
    }

    function mostrarError($input, mensaje) {
        const $span = $('<span class="text-danger text-danger-cliente"></span>').text(mensaje);
        $input.closest('.col-md-6, .col-md-12, td, div').append($span);
    }

});
