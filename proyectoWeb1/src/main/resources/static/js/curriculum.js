function abrirPopUp(ruta) {
    document.getElementById("contenidoPopUp").src = ruta;
    document.getElementById("fondoOscuro").hidden = false;
    document.getElementById("popUp").hidden = false;
}

function cerrarPopUp() {
    document.getElementById("fondoOscuro").hidden = true;
    document.getElementById("popUp").hidden = true;
}

function guardarDatosPersonales() {
    var documentoPopUp = document.getElementById("contenidoPopUp").contentWindow.document;

    var nombre = documentoPopUp.getElementById("nombre").value;
    var email = documentoPopUp.getElementById("email").value;
    var telefono = documentoPopUp.getElementById("telefono").value;
    var ciudad = documentoPopUp.getElementById("ciudad").value;
    var fechaNacimiento = documentoPopUp.getElementById("fechaNacimiento").value;
    var dniNie = documentoPopUp.getElementById("dniNie").value;

    document.getElementById("nombreCompleto").value = nombre;
    document.getElementById("email").value = email;
    document.getElementById("telefono").value = telefono;
    document.getElementById("ciudad").value = ciudad;
    document.getElementById("fechaNacimiento").value = fechaNacimiento;
    document.getElementById("dniNie").value = dniNie;

    document.getElementById("vistaNombre").textContent = nombre;
    document.getElementById("vistaEmail").textContent = "Email: " + email;
    document.getElementById("vistaTelefono").textContent = "Teléfono: " + telefono;
    document.getElementById("vistaCiudad").textContent = "Ciudad: " + ciudad;
    document.getElementById("vistaFechaNacimiento").textContent = "Fecha de nacimiento: " + fechaNacimiento;
    document.getElementById("vistaDniNie").textContent = "DNI/NIE: " + dniNie;

    cerrarPopUp();
}

function guardarPerfilProfesional() {
    var documentoPopUp = document.getElementById("contenidoPopUp").contentWindow.document;

    var perfilProfesional = documentoPopUp.getElementById("perfilProfesional").value;

    document.getElementById("perfilProfesional").value = perfilProfesional;

    document.getElementById("vistaPerfilProfesional").textContent = perfilProfesional;

    cerrarPopUp();
}

function guardarFormacion() {
    var documentoPopUp = document.getElementById("contenidoPopUp").contentWindow.document;

    var formacion = documentoPopUp.getElementById("formacion").value;

    document.getElementById("formacion").value = formacion;
    document.getElementById("vistaFormacion").textContent = formacion;

    cerrarPopUp();
}

function guardarExperiencias() {
    var documentoPopUp = document.getElementById("contenidoPopUp").contentWindow.document;

    var experiencias = documentoPopUp.getElementById("experiencias").value;

    document.getElementById("experiencias").value = experiencias;
    document.getElementById("vistaExperiencias").textContent = experiencias;

    cerrarPopUp();
}

function guardarCompetencias() {
    var documentoPopUp = document.getElementById("contenidoPopUp").contentWindow.document;

    var competencias = documentoPopUp.getElementById("competencias").value;

    document.getElementById("competencias").value = competencias;
    document.getElementById("vistaCompetencias").textContent = competencias;

    cerrarPopUp();
}

function guardarAptitudes() {
    var documentoPopUp = document.getElementById("contenidoPopUp").contentWindow.document;

    var aptitudes = documentoPopUp.getElementById("aptitudes").value;

    document.getElementById("aptitudes").value = aptitudes;
    document.getElementById("vistaAptitudes").textContent = aptitudes;

    cerrarPopUp();
}

function guardarIdiomas() {
    var documentoPopUp = document.getElementById("contenidoPopUp").contentWindow.document;

    var idiomas = documentoPopUp.getElementById("idiomas").value;

    document.getElementById("idiomas").value = idiomas;
    document.getElementById("vistaIdiomas").textContent = idiomas;

    cerrarPopUp();
}

function editarDatosPersonales() {
    //Espera a que se cargue el popup antes de intentar acceder a su contenido.
    var iframe = document.getElementById("contenidoPopUp");

    iframe.onload = function () {
        var documentoPopUp = iframe.contentWindow.document;

        documentoPopUp.getElementById("nombre").value = document.getElementById("nombreCompleto").value;
        documentoPopUp.getElementById("email").value = document.getElementById("email").value;
        documentoPopUp.getElementById("telefono").value = document.getElementById("telefono").value;
        documentoPopUp.getElementById("ciudad").value = document.getElementById("ciudad").value;
        documentoPopUp.getElementById("fechaNacimiento").value = document.getElementById("fechaNacimiento").value;
        documentoPopUp.getElementById("dniNie").value = document.getElementById("dniNie").value;
    };

    abrirPopUp('/curriculum/popups/datos-personales');
}

function editarPerfilProfesional() {
    var iframe = document.getElementById("contenidoPopUp");

    iframe.onload = function () {
        var documentoPopUp = iframe.contentWindow.document;

        documentoPopUp.getElementById("perfilProfesional").value = document.getElementById("perfilProfesional").value;
    };

    abrirPopUp('/curriculum/popups/perfil-profesional');
}

function editarFormacion() {
    var iframe = document.getElementById("contenidoPopUp");

    iframe.onload = function () {
        var documentoPopUp = iframe.contentWindow.document;

        documentoPopUp.getElementById("formacion").value = document.getElementById("formacion").value;
    };

    abrirPopUp('/curriculum/popups/formacion');
}

function editarExperiencias() {
    var iframe = document.getElementById("contenidoPopUp");

    iframe.onload = function () {
        var documentoPopUp = iframe.contentWindow.document;

        documentoPopUp.getElementById("experiencias").value = document.getElementById("experiencias").value;
    };

    abrirPopUp('/curriculum/popups/experiencias');
}

function editarCompetencias() {
    var iframe = document.getElementById("contenidoPopUp");

    iframe.onload = function () {
        var documentoPopUp = iframe.contentWindow.document;

        documentoPopUp.getElementById("competencias").value = document.getElementById("competencias").value;
    };

    abrirPopUp('/curriculum/popups/competencias');
}

function editarAptitudes() {
    var iframe = document.getElementById("contenidoPopUp");

    iframe.onload = function () {
        var documentoPopUp = iframe.contentWindow.document;

        documentoPopUp.getElementById("aptitudes").value = document.getElementById("aptitudes").value;
    };

    abrirPopUp('/curriculum/popups/aptitudes');
}

function editarIdiomas() {
    var iframe = document.getElementById("contenidoPopUp");

    iframe.onload = function () {
        var documentoPopUp = iframe.contentWindow.document;

        documentoPopUp.getElementById("idiomas").value = document.getElementById("idiomas").value;
    };

    abrirPopUp('/curriculum/popups/idiomas');
}

// Función para descargar el currículum en el formato seleccionado
function descargarCv() {

    // Obtenemos el formato seleccionado
    let formato = document.getElementById("formatoDescarga").value;

    // Obtenemos el elemento HTML que contiene el currículum
    let elemento = document.querySelector(".documentoCv");
    elemento.scrollIntoView();
    // Comprobamos si el formato seleccionado es PDF
    if (formato === "pdf") {

        // Opciones para configurar el PDF
       let opciones = {
            margin: 10,
            filename: "curriculum.pdf",
            image: { type: "jpeg", quality: 0.98 },
            html2canvas: {
                scale: 2,
                scrollY: 0
            },
            jsPDF: {
                unit: "mm",
                format: "a4",
                orientation: "portrait"
            }
        };

        // Generamos y descargamos el PDF
        html2pdf().set(opciones).from(elemento).save();

    }

    // Comprobamos si el formato seleccionado es Word
    else if (formato === "word") {

        // Aquí añadiremos la generación del documento Word

    }

    // Comprobamos si el formato seleccionado es TXT
    else if (formato === "txt") {

        // Aquí añadiremos la generación del archivo de texto

    }
}