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