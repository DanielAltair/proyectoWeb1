function abrirPopUp() {
    document.getElementById("contenidoPopUp").src =
        "/curriculum/popups/datos-personales";

    document.getElementById("fondoOscuro").hidden = false;
    document.getElementById("popUp").hidden = false;
}

function cerrarPopUp() {
    document.getElementById("fondoOscuro").hidden = true;
    document.getElementById("popUp").hidden = true;
}