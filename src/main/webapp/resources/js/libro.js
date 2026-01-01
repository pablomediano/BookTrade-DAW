$(document).ready(function () {

    const $form = $('#formRegistro');
    const $titulo = $('[id$=":titulo"]');
    const $autor = $('[id$=":autor"]');
    const $estado = $('[id$=":estado"]');

    $form.on('submit', function (e) {
        let erroresCount = 0;
        $('.text-danger-cliente').remove(); //Elimina los nodos previos del DOM


        const valTitulo = $titulo.val().trim();
        if (valTitulo.length < 1 ) {
            mostrarError($titulo, 'El título debe tener al menos 1 letra');
            erroresCount++;
        }

        const valAutor = $autor.val().trim();
        if (valAutor.length < 1) {
            mostrarError($autor, 'El autor debe tener al menos 1 letra');
            erroresCount++;
        }

        if ($estado.val() === '') {
            mostrarError($estado, 'Debe seleccionar un estado del libro');
            erroresCount++;
        }

        if (erroresCount > 0) {
            e.preventDefault();
        }
    });

    function mostrarError($input, mensaje) {
        const $span = $('<span class="text-danger text-danger-cliente"></span>')
            .text(mensaje);
        $input.closest('.col-md-6, .col-12').append($span); //Insercción dinámica de elementos en el DOM
    }

});
